package com.schedulink.consultant.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.consultant.client.SystemFeignClient;
import com.schedulink.consultant.dao.ConsultantDao;
import com.schedulink.consultant.dto.ConsultantBookedSlotDto;
import com.schedulink.consultant.dto.ConsultantDto;
import com.schedulink.consultant.dto.ReviewDto;
import com.schedulink.consultant.dto.ReviewResponseDto;
import com.schedulink.consultant.dto.TimeSlotDto;
import com.schedulink.consultant.dto.TimeSlotResponseDto;
import com.schedulink.consultant.entity.Consultant;
import com.schedulink.consultant.entity.Review;
import com.schedulink.consultant.entity.Schedule;
import com.schedulink.consultant.entity.TimeSlot;
import com.schedulink.consultant.util.BookingIdGenerator;
import com.schedulink.consultant.util.PasswordUtil;

import feign.FeignException;

@Service
public class ConsultantServiceImpl implements ConsultantService{
	
	@Autowired
	private ConsultantDao consultantDao;
	
	@Autowired
	private SystemFeignClient systemFeignClient;
	
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public String loginAuth(String consultantId, String password) {
		Optional<Consultant> optionalConsultant=
				consultantDao
				.getConsultantByConsultantId(consultantId);
		if(optionalConsultant.isEmpty()) {
			throw new RuntimeException("Invalid credentials");
		}
		String hashedPassword=
				optionalConsultant
				.get()
				.getPassword();
		boolean ispasswordValid=
				PasswordUtil
				.isMatches(password, hashedPassword);
		if(!ispasswordValid) {
			throw new RuntimeException("Invalid credentials");
		}
		return optionalConsultant
				.get()
				.getEmail();
				
	}
	
	
	@Override
	public String getConsultantDetails(String email) {
		Consultant consultant = 
        		consultantDao
        		.getConsultantById(email)
                .orElseThrow(() -> new RuntimeException("Invalid Consultant Email"));
		return consultant
				.getName();
	}
	
	@Override
	public List<ConsultantDto> getAllConsultants() {

	    List<Consultant> consultants = consultantDao.getAllConsultant();

	    return consultants.stream()
	            .map(consultant -> ConsultantDto.builder()
	                    .email(consultant.getEmail())
	                    .name(consultant.getName())
	                    .address(consultant.getAddress())
	                    .pincode(consultant.getPincode())
	                    .rating(consultant.getRating())
	                    .specialization(consultant.getSpecialization())
	                    .build())
	            .toList();
	}
	
	
	@Override
	public Schedule createSchedule(String email, LocalDate date) {

        
        Consultant consultant = consultantDao.getConsultantById(email)
                .orElseThrow(() -> new RuntimeException("Invalid Consultant Email"));

        
        boolean exists = consultant.getSchedules().stream()
                .anyMatch(schedule -> schedule.getDate().equals(date));

        if (exists) {
            throw new RuntimeException("Schedule already exists for this date");
        }

        
        Schedule schedule = new Schedule();
        schedule.setDate(date);
        schedule.setConsultant(consultant);

        
        consultant.getSchedules().add(schedule);

        
        consultantDao
        .updateConsultant(consultant);

        return schedule;
    }
	
	
	@Override
	public List<TimeSlotDto> getSlotsByEmailAndDate(String email, LocalDate date) {

     
        Consultant consultant = 
        		consultantDao
        		.getConsultantById(email)
                .orElseThrow(() -> new RuntimeException("Invalid Consultant Email"));

        
        Schedule schedule = consultant.getSchedules().stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Schedule does not exist for this date"));

        
        return schedule.getSlots().stream()
                .map(slot -> TimeSlotDto.builder()
                        .slotId(slot.getSlotId())
                        .startTime(slot.getStartTime())
                        .endTime(slot.getEndTime())
                        .status(slot.getStatus())
                        .type(slot.getType())
                        .price(slot.getPrice())
                        .build())
                .toList();
    }
	
	
	@Override
	public List<TimeSlotDto> createTimeSlots(
        String email,
        LocalDate date,
        LocalTime startTime,
        LocalTime endTime,
        int breakMinutes,
        int numberOfSlots,
        Double price
		) {

    
		    Consultant consultant = consultantDao.getConsultantById(email)
		            .orElseThrow(() -> new RuntimeException("Invalid Consultant Email"));
		
		    
		    Schedule schedule = consultant.getSchedules().stream()
		            .filter(s -> s.getDate().equals(date))
		            .findFirst()
		            .orElseThrow(() -> new RuntimeException("Schedule not found for this date"));
		
		    List<TimeSlot> existingSlots = schedule.getSlots();
		
		    
		    if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
		        throw new RuntimeException("Invalid time range");
		    }
		
		    
		    long totalMinutes = java.time.Duration.between(startTime, endTime).toMinutes();
		    long totalBreakTime = (long) (numberOfSlots - 1) * breakMinutes;
		    long slotDuration = (totalMinutes - totalBreakTime) / numberOfSlots;
		
		    if (slotDuration <= 0) {
		        throw new RuntimeException("Invalid slot configuration (duration <= 0)");
		    }
		
		    
		    List<TimeSlot> newSlots = new ArrayList<>();
		    LocalTime currentStart = startTime;
		
		    for (int i = 0; i < numberOfSlots; i++) {
		
		        LocalTime currentEnd = currentStart.plusMinutes(slotDuration);
		
		        if (currentEnd.isAfter(endTime)) {
		            throw new RuntimeException("Slots exceed allowed end time");
		        }
		
		        TimeSlot slot = TimeSlot.builder()
		                .startTime(currentStart)
		                .endTime(currentEnd)
		                .status("AVAILABLE")
		                .type("NORMAL")
		                .price(price)
		                .schedule(schedule)
		                .build();
		
		        newSlots.add(slot);
		
		        
		        currentStart = currentEnd.plusMinutes(breakMinutes);
		    }
		
		    
		    for (TimeSlot newSlot : newSlots) {
		        for (TimeSlot existing : existingSlots) {
		
		            boolean isClash =
		                    newSlot.getStartTime().isBefore(existing.getEndTime()) &&
		                    newSlot.getEndTime().isAfter(existing.getStartTime());
		
		            if (isClash) {
		                throw new RuntimeException(
		                        "Slot clash detected with existing slot: "
		                                + existing.getStartTime() + " - " + existing.getEndTime()
		                );
		            }
		        }
		    }
		
		    
		    existingSlots.addAll(newSlots);
		    consultantDao.updateSchedule(schedule);
		
		    
		    return schedule.getSlots().stream()
		            .sorted((s1, s2) -> s1.getStartTime().compareTo(s2.getStartTime()))
		            .map(slot -> TimeSlotDto.builder()
		                    .slotId(slot.getSlotId())
		                    .startTime(slot.getStartTime())
		                    .endTime(slot.getEndTime())
		                    .status(slot.getStatus())
		                    .type(slot.getType())
		                    .price(slot.getPrice())
		                    .build())
		            .toList();
	}
	
	@Override
	public Double getSlotPrice(Long slotId) {
		
		System.out.println("h1");

	    TimeSlot slot = consultantDao.getTimeSlotById(slotId)
	            .orElseThrow(() -> new RuntimeException("Invalid Slot ID"));
	    
	    System.out.println("h2");
	    
	    if(!slot.getStatus().equalsIgnoreCase("AVAILABLE")) {
			throw new RuntimeException("Request cannot be processed");
		}
	    
	    System.out.println("h3");

	    return slot.getPrice();
	}
	
	
	
	@Override
	public ConsultantBookedSlotDto bookSlot(Long slotId, String userName, String userEmail) {

	    
	    TimeSlot slot = consultantDao.getTimeSlotById(slotId)
	            .orElseThrow(() -> new RuntimeException("Invalid Slot ID"));

	    
	    if (!"AVAILABLE".equalsIgnoreCase(slot.getStatus())) {
	        throw new RuntimeException("Slot is already booked");
	    }

	    
	    slot.setStatus("BOOKED");
	    slot.setUserName(userName);
	    slot.setUserEmail(userEmail);

	    
	    slot.setBookingId(BookingIdGenerator.generateBookingId());

	    
	    TimeSlot bookingDone=consultantDao.updateTimeSlot(slot);

	    
	    return ConsultantBookedSlotDto
	    		.builder()
	    		.bookingId(bookingDone.getBookingId())
	    		.email(bookingDone.getSchedule().getConsultant().getEmail())
	    		.endTime(bookingDone.getEndTime())
	    		.name(bookingDone.getSchedule().getConsultant().getName())
	    		.price(bookingDone.getPrice())
	    		.slotId(bookingDone.getSlotId())
	    		.startTime(bookingDone.getStartTime())
	    		.status(bookingDone.getStatus())
	    		.type(bookingDone.getType())
	    		.date(bookingDone.getSchedule().getDate())
	    		.build();
	    	
	}
	
	
	@Override
	public List<TimeSlotResponseDto> getTodayBookedSlots(String email) {

	    
	    Consultant consultant = consultantDao.getConsultantById(email)
	            .orElseThrow(() -> new RuntimeException("Consultant not found"));

	    
	    LocalDate today = LocalDate.now();

	    
	    Optional<Schedule> optionalSchedule = consultant.getSchedules()
	            .stream()
	            .filter(schedule -> schedule.getDate().equals(today))
	            .findFirst();

	    
	    if (optionalSchedule.isEmpty()) {
	        return new ArrayList<>();
	    }

	    Schedule schedule = optionalSchedule.get();

	    
	    return schedule.getSlots()
	            .stream()
	            .filter(slot -> "BOOKED".equalsIgnoreCase(slot.getStatus()))
	            .sorted((s1, s2) -> s1.getStartTime().compareTo(s2.getStartTime()))
	            .map(slot -> TimeSlotResponseDto.builder()
	                    .slotId(slot.getSlotId())
	                    .startTime(slot.getStartTime())
	                    .endTime(slot.getEndTime())
	                    .status(slot.getStatus())
	                    .type(slot.getType())
	                    .userName(slot.getUserName())
	                    .bookingId(slot.getBookingId())
	                    .build())
	            .toList();
	}
	
	
	
	
	
	
	
	@Override
	public List<TimeSlotResponseDto> getTodayTotalBookedSlots(String email) {

	    
	    Consultant consultant = consultantDao.getConsultantById(email)
	            .orElseThrow(() -> new RuntimeException("Consultant not found"));

	    
	    LocalDate today = LocalDate.now();

	    
	    Optional<Schedule> optionalSchedule = consultant.getSchedules()
	            .stream()
	            .filter(schedule -> schedule.getDate().equals(today))
	            .findFirst();

	    
	    if (optionalSchedule.isEmpty()) {
	        return new ArrayList<>();
	    }

	    Schedule schedule = optionalSchedule.get();

	    
	    return schedule.getSlots()
	            .stream()
	            .filter(slot -> "BOOKED".equalsIgnoreCase(slot.getStatus()) || "VERIFIED".equalsIgnoreCase(slot.getStatus()))
	            .sorted((s1, s2) -> s1.getStartTime().compareTo(s2.getStartTime()))
	            .map(slot -> TimeSlotResponseDto.builder()
	                    .slotId(slot.getSlotId())
	                    .startTime(slot.getStartTime())
	                    .endTime(slot.getEndTime())
	                    .status(slot.getStatus())
	                    .type(slot.getType())
	                    .userName(slot.getUserName())
	                    .bookingId(slot.getBookingId())
	                    .build())
	            .toList();
	}
	
	
	
	
	@Override
	public void verifyConsultantSlot(String bookingId, String otp) {
		try {
			systemFeignClient
			.bookConsultantSlot(bookingId, otp);
			
			TimeSlot slot=
					consultantDao
					.getSlotByBookingId(bookingId)
					.get();
			slot.setStatus("VERIFIED");
			consultantDao
			.updateTimeSlot(slot);
		
		} catch (FeignException e) {
			throw new RuntimeException("Verification failed");
		}
	}
	
	
	
	
	
	@Override
	public boolean addReview(String consultantEmail, ReviewDto review) {

	    Consultant consultant = consultantDao.getConsultantById(consultantEmail).get();

	    
	    if (review.getRating() < 1 || review.getRating() > 5) {
	        return false;
	    }

	    Review reviewEntity = mapper.map(review, Review.class);

	    if (consultant.getReviews() == null) {
	        consultant.setReviews(new ArrayList<>());
	    }

	    
	    consultant.getReviews().add(reviewEntity);

	    
	    if (consultant.getTotalRating() == null) {
	        consultant.setTotalRating(0);
	    }

	    if (consultant.getTotalReviews() == null) {
	        consultant.setTotalReviews(0);
	    }

	    
	    consultant.setTotalRating(consultant.getTotalRating() + review.getRating());
	    consultant.setTotalReviews(consultant.getTotalReviews() + 1);

	    
	    double avg = (double) consultant.getTotalRating() / consultant.getTotalReviews();

	    
	    avg = Math.round(avg * 10.0) / 10.0;

	    consultant.setRating(avg);

	    
	    consultantDao.updateConsultant(consultant);

	    return true;
	}	
	
	
	
	@Override
	public Optional<List<ReviewResponseDto>> getAllReviews(String email){
		Optional<Consultant> optionalConsultant=
				consultantDao
				.getConsultantById(email);
		if(optionalConsultant.isEmpty()) {
			return Optional.empty();
		}
		List<ReviewResponseDto> response=
				optionalConsultant
				.get()
				.getReviews()
				.stream()
				.map(e->mapper.map(e, ReviewResponseDto.class))
				.toList();
		return Optional.of(response);
	}
	
	
	

}

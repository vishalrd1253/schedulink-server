package com.schedulink.hospital.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.hospital.dao.HospitalDao;
import com.schedulink.hospital.dto.DailyAnalysisDto;
import com.schedulink.hospital.dto.DoctorResponseDto;
import com.schedulink.hospital.dto.HospitalOverviewDto;
import com.schedulink.hospital.dto.ReviewDto;
import com.schedulink.hospital.dto.ReviewResponseDto;
import com.schedulink.hospital.dto.TodayAppointmentDto;
import com.schedulink.hospital.entity.Doctor;
import com.schedulink.hospital.entity.Hospital;
import com.schedulink.hospital.entity.Review;
import com.schedulink.hospital.entity.TimeSlot;
import com.schedulink.hospital.util.PasswordUtil;

@Service
public class HospitalServiceImpl implements HospitalService{


	
	@Autowired
	private HospitalDao hospitalDao;
	
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public boolean isEmailExists(String email) {
		return hospitalDao.checkEmailExists(email);
	}
	
	
	@Override
	public String hospitalLogin(String hospitalId, String password) {
		Optional<Hospital> optionalHospital=
				hospitalDao
				.getHospitalByHospitalID(hospitalId);
		if(optionalHospital.isEmpty()) {
			throw new RuntimeException("Invalid Credentials");
		}
		Hospital hospital=
				optionalHospital
				.get();
		boolean isPasswordValid=
				PasswordUtil
				.isMatches(password, hospital.getPassword());
		if(!isPasswordValid) {
			throw new RuntimeException("Invalid Credentials");
		}
		return hospital.getEmail();
	}
	
	
	
	
	@Override
	public boolean addReview(String hospitalEmail, ReviewDto review) {

	    Hospital hospital = hospitalDao.getHospitalByEmailId(hospitalEmail).get();

	    
	    if (review.getRating() < 1 || review.getRating() > 5) {
	        return false;
	    }

	    Review reviewEntity = mapper.map(review, Review.class);

	    if (hospital.getReviews() == null) {
	        hospital.setReviews(new ArrayList<>());
	    }

	    
	    hospital.getReviews().add(reviewEntity);

	    
	    if (hospital.getTotalRating() == null) {
	        hospital.setTotalRating(0);
	    }

	    if (hospital.getTotalReviews() == null) {
	        hospital.setTotalReviews(0);
	    }

	    
	    hospital.setTotalRating(hospital.getTotalRating() + review.getRating());
	    hospital.setTotalReviews(hospital.getTotalReviews() + 1);

	    
	    double avg = (double) hospital.getTotalRating() / hospital.getTotalReviews();

	    
	    avg = Math.round(avg * 10.0) / 10.0;

	    hospital.setRating(avg);

	    
	    hospitalDao.updateHospital(hospital);

	    return true;
	}		
	
	
	@Override
	public String getHospitalByEmailId(String email) {
		Optional<Hospital> optionalHospital=
				hospitalDao
				.getHospitalByEmailId(email);
		if (optionalHospital.isEmpty()) {
	        throw new RuntimeException("Invalid Hospital id");
	    }
		return optionalHospital
				.get()
				.getName();
	}
	
	@Override
	public List<DoctorResponseDto> getAllDoctorsInHospital(String emailId){
		List<Doctor> doctorsEntity=hospitalDao.getHospitalByEmailId(emailId)
												.get()
												.getDoctors();
		List<DoctorResponseDto> doctorResponse=doctorsEntity.stream()
															.map(de->{
																return mapper.map(de, DoctorResponseDto.class);
															})
															.toList();
		return doctorResponse;
	}     
	
	
	@Override
	public List<HospitalOverviewDto> getAllHospitals(){
		List<HospitalOverviewDto> hospitals=hospitalDao
												.getAllHospital()
												.stream()
												.map(he->mapper.map(he, HospitalOverviewDto.class))
												.toList();
		return hospitals;
	}
	
	
	@Override
	public Optional<List<ReviewResponseDto>> getAllReviews(String email){
		Optional<Hospital> optionalHospital=
				hospitalDao
				.getHospitalByEmailId(email);
		if(optionalHospital.isEmpty()) {
			return Optional.empty();
		}
		List<ReviewResponseDto> response=
				optionalHospital
				.get()
				.getReviews()
				.stream()
				.map(e->mapper.map(e, ReviewResponseDto.class))
				.toList();
		return Optional.of(response);
	}
	
	
	@Override
	public List<TodayAppointmentDto> getDailyData(String email) {

	    Optional<Hospital> optionalHospital =
	            hospitalDao.getHospitalByEmailId(email);

	    if (optionalHospital.isEmpty()) {
	        throw new RuntimeException("Invalid Hospital id");
	    }

	    Hospital hospital = optionalHospital.get();

	    LocalDate today = LocalDate.now();

	    
	    List<TimeSlot> bookedSlots=
	    		hospital
	    		.getDoctors()
	    		.stream()
	    		.flatMap(doc->doc.getSchedules().stream())
	    		.filter(schedule->schedule.getDate().equals(today))
	    		.flatMap(schedule->schedule.getSlots().stream())
	    		.filter(slot->"BOOKED".equalsIgnoreCase(slot.getStatus()) || "VERIFIED".equalsIgnoreCase(slot.getStatus()))
	    		.toList();
	    

	    List<TodayAppointmentDto> todaysAppointments=
	    		bookedSlots
	    		.stream()
	    		.map(slot->{
	    			return TodayAppointmentDto
	    					.builder()
	    					.bookingId(slot.getBookingId())
	    					.doctorName(slot.getSchedule().getDoctor().getName())
	    					.slotId(slot.getSlotId())
	    					.speciality(slot.getSchedule().getDoctor().getSpeciality())
	    					.startTime(slot.getStartTime())
	    					.type(slot.getType())
	    					.userName(slot.getUserName())
	    					.build();
	    		})
	    		.toList();
	    
	    return todaysAppointments;
	}
	
	
	@Override
	public DailyAnalysisDto getAnalysis(String email) {
		List<TodayAppointmentDto> getTodayAppointments=
				getDailyData(email);
		Integer todayAppointmentCount=
				getTodayAppointments.size();
		Integer getDoctorCount=
				hospitalDao.getHospitalByEmailId(email)
				.get()
				.getDoctors()
				.size();
		Integer emergencySlotCount=
				getTodayEmergencySlots(email)
				.size();
		return DailyAnalysisDto
		.builder()
		.appointements(todayAppointmentCount)
		.doctors(getDoctorCount)
		.emergencyAppointments(emergencySlotCount)
		.todayAppointment(new ArrayList<>(getTodayAppointments))
		.build();
		
	}
	
	
	
	@Override
	public List<TodayAppointmentDto> getDailyDataByDoctor(String email, Long doctorId) {

	    Hospital hospital = hospitalDao.getHospitalByEmailId(email)
	            .orElseThrow(() -> new RuntimeException("Invalid Hospital id"));

	    LocalDate today = LocalDate.now();

	    return hospital.getDoctors()
	            .stream()

	            // ✅ filter only required doctor
	            .filter(doc -> doc.getId().equals(doctorId))

	            // schedules
	            .flatMap(doc -> doc.getSchedules().stream())

	            // today's schedules
	            .filter(schedule -> schedule.getDate().equals(today))

	            // slots
	            .flatMap(schedule -> schedule.getSlots().stream())

	            // booked slots
	            .filter(slot -> "BOOKED".equalsIgnoreCase(slot.getStatus()))

	            // DTO mapping
	            .map(slot -> TodayAppointmentDto.builder()
	                    .bookingId(slot.getBookingId())
	                    .doctorName(slot.getSchedule().getDoctor().getName())
	                    .slotId(slot.getSlotId())
	                    .speciality(slot.getSchedule().getDoctor().getSpeciality())
	                    .startTime(slot.getStartTime())
	                    .type(slot.getType())
	                    .userName(slot.getUserName())
	                    .build()
	            )
	            .toList();
	}
	
	
	
	@Override
	public List<TodayAppointmentDto> getTodayEmergencySlots(String email){
		List<TodayAppointmentDto> todayAppointments=
				getDailyData(email);
		List<TodayAppointmentDto> todayEmergencySlots=
				todayAppointments
				.stream()
				.filter(e->e.getType().equalsIgnoreCase("EMERGENCY"))
				.toList();
		return todayEmergencySlots;
	}
	
	
}

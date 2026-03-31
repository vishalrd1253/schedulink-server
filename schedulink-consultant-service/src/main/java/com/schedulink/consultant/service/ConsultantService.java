package com.schedulink.consultant.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import com.schedulink.consultant.dto.ConsultantBookedSlotDto;
import com.schedulink.consultant.dto.ConsultantDto;
import com.schedulink.consultant.dto.ReviewDto;
import com.schedulink.consultant.dto.ReviewResponseDto;
import com.schedulink.consultant.dto.TimeSlotDto;
import com.schedulink.consultant.dto.TimeSlotResponseDto;
import com.schedulink.consultant.entity.Schedule;

public interface ConsultantService {
	String loginAuth(String consultantId, String password);
	Schedule createSchedule(String email, LocalDate date);
	List<TimeSlotDto> getSlotsByEmailAndDate(String email, LocalDate date);
	List<TimeSlotDto> createTimeSlots(
	        String email,
	        LocalDate date,
	        LocalTime startTime,
	        LocalTime endTime,
	        int breakMinutes,
	        int numberOfSlots,
	        Double price
	);
	ConsultantBookedSlotDto bookSlot(Long slotId, String userName, String userEmail);
	List<ConsultantDto> getAllConsultants();
	Double getSlotPrice(Long slotId);
	List<TimeSlotResponseDto> getTodayBookedSlots(String email);
	String getConsultantDetails(String email);
	void verifyConsultantSlot(String bookingId, String otp);
	boolean addReview(String consultantEmail, ReviewDto review);
	Optional<List<ReviewResponseDto>> getAllReviews(String email);
	List<TimeSlotResponseDto> getTodayTotalBookedSlots(String email);
	
}

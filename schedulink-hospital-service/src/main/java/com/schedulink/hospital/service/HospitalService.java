package com.schedulink.hospital.service;

import java.util.List;
import java.util.Optional;

import com.schedulink.hospital.dto.DailyAnalysisDto;
import com.schedulink.hospital.dto.DoctorResponseDto;
import com.schedulink.hospital.dto.HospitalOverviewDto;
import com.schedulink.hospital.dto.ReviewDto;
import com.schedulink.hospital.dto.ReviewResponseDto;
import com.schedulink.hospital.dto.TodayAppointmentDto;

public interface HospitalService {
	boolean isEmailExists(String email);
	boolean addReview(String hospitalEmail, ReviewDto review);
	List<DoctorResponseDto> getAllDoctorsInHospital(String emailId);
	List<HospitalOverviewDto> getAllHospitals();
	Optional<List<ReviewResponseDto>> getAllReviews(String email);
	List<TodayAppointmentDto> getDailyData(String email);
	DailyAnalysisDto getAnalysis(String email);
	List<TodayAppointmentDto> getDailyDataByDoctor(String email, Long doctorId);
	List<TodayAppointmentDto> getTodayEmergencySlots(String email);
	String hospitalLogin(String hospitalId, String password);
	String getHospitalByEmailId(String email);
}

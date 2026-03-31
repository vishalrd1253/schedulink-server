package com.schedulink.hospital.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.hospital.dto.ApiResponse;
import com.schedulink.hospital.dto.DailyAnalysisDto;
import com.schedulink.hospital.dto.DoctorResponseDto;
import com.schedulink.hospital.dto.HospitalOverviewDto;
import com.schedulink.hospital.dto.LoginDto;
import com.schedulink.hospital.dto.MessageResponse;
import com.schedulink.hospital.dto.ReviewDto;
import com.schedulink.hospital.dto.ReviewResponseDto;
import com.schedulink.hospital.dto.TodayAppointmentDto;
import com.schedulink.hospital.service.HospitalService;

@RestController
@RequestMapping("schedulink/api/hospital/service")
public class HospitalController {

    private final RegistrationSessionController registrationSessionController;
	
	@Autowired
	private HospitalService hospitalService;


    HospitalController(RegistrationSessionController registrationSessionController) {
        this.registrationSessionController = registrationSessionController;
    }
	
	
	@PostMapping("review/{hospitalEmail}")
    public ResponseEntity<MessageResponse> addReview(
            @PathVariable String hospitalEmail,
            @RequestBody ReviewDto reviewDto) {

        boolean isEmailValid=hospitalService.isEmailExists(hospitalEmail);
        
        if(!isEmailValid) {
        	return ResponseEntity.status(404).body(new MessageResponse("Hospital email id does not exists"));
        }
        
        boolean response=hospitalService.addReview(hospitalEmail, reviewDto);
        
        if(!response) {
        	return ResponseEntity.status(404).body(new MessageResponse("Review submission failed"));
        }
        
        return ResponseEntity.status(200).body(new MessageResponse("Review submitted successfully"));
    }
	
	
	@GetMapping("get-hospital-name/{email}")
	public ResponseEntity<ApiResponse<String>> getHospitalName(@PathVariable String email){
		String response=
				hospitalService
				.getHospitalByEmailId(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	
	@GetMapping("get-doctors/{emailId}")
    public ResponseEntity<?> getAllDoctors(@PathVariable String emailId) {
		boolean isValidEmail=hospitalService.isEmailExists(emailId);
		if(!isValidEmail) {
			return ResponseEntity.status(404).body(new MessageResponse("Invalid hospital id"));
		}
		List<DoctorResponseDto> response=hospitalService.getAllDoctorsInHospital(emailId);
		return ResponseEntity.status(200).body(new ApiResponse(response.size()+" doctors fetched successfully", response));
    }
	
	
	@GetMapping("get-all-hospitals")
	public ResponseEntity<ApiResponse<List<HospitalOverviewDto>>> getAllHospitals(){
		List<HospitalOverviewDto> response=hospitalService.
													getAllHospitals();
		return ResponseEntity.status(200).body(new ApiResponse(response.size()+" hospitals fetched successfully", response));
	}
	
	@GetMapping("get-all-reviews/{email}")
	public ResponseEntity<?> getAllreviews(@PathVariable String email){
		Optional<List<ReviewResponseDto>> response=
				hospitalService
				.getAllReviews(email);
		if(response.isEmpty()) {
			return ResponseEntity
					.status(400)
					.body(new MessageResponse("Invalid Hospital id"));
		}
		return ResponseEntity
				.status(200)
				.body(new ApiResponse(response.get().size()+" reviews fetched successfully",
						response.get()));
		
	}
	
	@GetMapping("get-today-analysis/{email}")
	public ResponseEntity<ApiResponse<DailyAnalysisDto>> getTodayData(@PathVariable String email){
		DailyAnalysisDto response=
				hospitalService
				.getAnalysis(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	
	
	@GetMapping("get-today-appointments/{email}")
	public ResponseEntity<ApiResponse<DailyAnalysisDto>> getTodayAppointments(@PathVariable String email){
		List<TodayAppointmentDto> response=
				hospitalService
				.getDailyData(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	
	@GetMapping("get-today-appointments-by-doctor/{email}/{doctorId}")
	public ResponseEntity<ApiResponse<DailyAnalysisDto>> getTodayAppointmentsByDoctorId(@PathVariable String email, @PathVariable Long doctorId){
		List<TodayAppointmentDto> response=
				hospitalService
				.getDailyDataByDoctor(email, doctorId);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	@PostMapping("login")
	public ResponseEntity<ApiResponse<String>> hospitalLoginAuth(@RequestBody LoginDto loginDto){
		String response=
				hospitalService
				.hospitalLogin(
						loginDto.getHospitalId(),
						loginDto.getPassword());
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	

}

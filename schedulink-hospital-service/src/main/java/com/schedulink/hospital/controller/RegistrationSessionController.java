package com.schedulink.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.hospital.dto.ApiResponse;
import com.schedulink.hospital.dto.HospitalInfoDto;
import com.schedulink.hospital.dto.MessageResponse;
import com.schedulink.hospital.dto.SessionDoctorDto;
import com.schedulink.hospital.service.HospitalService;
import com.schedulink.hospital.service.RegistrationSessionService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/schedulink/api/hospital/session")
public class RegistrationSessionController {
	
	@Autowired
	private RegistrationSessionService registrationSessionService;
	
	@Autowired
	private HospitalService hospitalService;
	
	
	@PostMapping("/create/{email}")
    public ResponseEntity<?> createSession(@PathVariable String email, HttpSession httpSession) {
		
		boolean isEmailExists=hospitalService.isEmailExists(email);
		
		if(isEmailExists) {
			return ResponseEntity.status(400).body(new MessageResponse("Email id already registered"));
		}

        String sessionId = registrationSessionService.createSession(email);

        httpSession.setAttribute("SESSION_ID", sessionId);
        
        return ResponseEntity
        		.status(200)
        		.body(new ApiResponse("Success",sessionId));

        
    }
	
	
	@PostMapping("/verify-otp/{sessionId}/{otp}")
	public ResponseEntity<MessageResponse> verifyOtp(@PathVariable String otp, @PathVariable String sessionId, HttpSession session) {

	    

	    boolean isVerified = registrationSessionService.verifyOtp(sessionId, otp);
	    
	    if(!isVerified) {
	    	return ResponseEntity.status(400).body(new MessageResponse("Otp verification failed"));
	    }
	    
	    return ResponseEntity.status(200).body(new MessageResponse("Otp verification success"));

	    
	}
	
	
	@PostMapping("/save-info/{sessionId}")
	public ResponseEntity<MessageResponse> saveInfo(
	        @RequestBody HospitalInfoDto info,
	        @PathVariable String sessionId,
	        HttpSession session) {

	    

	    boolean isSaved = registrationSessionService.saveInfoInSession(sessionId, info);

	    if (!isSaved) {
	    	return ResponseEntity.status(400).body(new MessageResponse("Unable to save the info"));
	    }

	    return ResponseEntity.status(200).body(new MessageResponse("Hospital info saved successfully"));
	}
	
	
	
	@PostMapping("/save-doctors/{sessionId}")
	public ResponseEntity<?> saveDoctors(
	        @RequestBody List<SessionDoctorDto> doctorDtos,
	        @PathVariable String sessionId,
	        HttpSession session) {

	    

	    String requestId=registrationSessionService.saveDoctorsInSession(sessionId, doctorDtos);
	    
	    session.removeAttribute("SESSION_ID");

	    return ResponseEntity.status(200).body(new ApiResponse("Request submitted successfully", requestId));
	}
	
}

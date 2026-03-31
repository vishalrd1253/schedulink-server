package com.schedulink.consultant.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.consultant.dto.ApiResponse;
import com.schedulink.consultant.dto.ConsultantInfo;
import com.schedulink.consultant.dto.MessageResponse;
import com.schedulink.consultant.service.RegistrationSessionService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("schedulink/api/consultant/registration")
public class RegistrationController {
		
		@Autowired
		private RegistrationSessionService registrationSessionService;
		
		
		@PostMapping("/verify-email/{email}")
	    public ResponseEntity<?> createSession(
	            @PathVariable String email,
	            HttpSession session) {

	        Optional<String> optionalSessionId = registrationSessionService.createSession(email);

	        if (optionalSessionId.isEmpty()) {
	            return ResponseEntity
	                    .status(400)
	                    .body(new MessageResponse("Email alredy registered"));
	        }

	        String sessionId = optionalSessionId.get();

	        session.setAttribute("CONSULTANT_SESSION_ID", sessionId);

	        return ResponseEntity
	        		.status(200)
	        		.body(new ApiResponse("Otp is send to your entered email",
<<<<<<< HEAD
	        				email));
	    }
		
		
		@PostMapping("/verify-otp/{otp}")
		public ResponseEntity<?> verifyOtp(
		        @PathVariable String otp,
		        HttpSession session) {

		    
		    String sessionId = (String) session.getAttribute("CONSULTANT_SESSION_ID");

		    if (sessionId == null) {
		        return ResponseEntity
		                .status(400)
		                .body(new MessageResponse("Session expired or not found"));
		    }
=======
	        				sessionId));
	    }
		
		
		@PostMapping("/verify-otp/{sessionId}/{otp}")
		public ResponseEntity<?> verifyOtp(
		        @PathVariable String otp,
		        @PathVariable String sessionId,
		        HttpSession session) {

		    
		    
>>>>>>> 7432cf6 (schedulink final release)

		    boolean isValid = registrationSessionService.verifyOtp(sessionId, otp);

		    if (!isValid) {
		        return ResponseEntity
		                .status(400)
		                .body(new MessageResponse("Invalid or expired OTP"));
		    }

		    
		    session.setAttribute("CONSULTANT_VERIFIED", true);

		    return ResponseEntity
		    		.status(200)
		    		.body(new MessageResponse("OTP verified successfully"));
		}
		
		
		
		
<<<<<<< HEAD
		@PostMapping("/complete-registration")
		public ResponseEntity<?> completeRegistration(
		        @RequestBody ConsultantInfo info,
		        HttpSession session) {

		    
		    String sessionId = (String) session.getAttribute("CONSULTANT_SESSION_ID");

		    if (sessionId == null) {
		        return ResponseEntity
		                .status(400)
		                .body(new MessageResponse("Session expired. Please restart registration."));
		    }

		    
		    Boolean isVerified = (Boolean) session.getAttribute("CONSULTANT_VERIFIED");

		    if (isVerified == null || !isVerified) {
		        return ResponseEntity
		                .status(400)
		                .body(new MessageResponse("Please verify OTP first"));
		    }
=======
		@PostMapping("/complete-registration/{sessionId}")
		public ResponseEntity<?> completeRegistration(
		        @RequestBody ConsultantInfo info,
		        @PathVariable String sessionId,
		        HttpSession session) {

		    
		    

		    
		    
>>>>>>> 7432cf6 (schedulink final release)

		    
		    Optional<String> optionalRequestId =
		            registrationSessionService.saveRequest(sessionId, info);

		    if (optionalRequestId.isEmpty()) {
		        return ResponseEntity
		                .status(400)
		                .body(new MessageResponse("Invalid session. Cannot proceed."));
		    }

		    String requestId = optionalRequestId.get();

		    
		    session.removeAttribute("CONSULTANT_SESSION_ID");
		    session.removeAttribute("CONSULTANT_VERIFIED");

		    return ResponseEntity
		    		.status(200)
		    		.body(new ApiResponse("Request submitted successfully. Your Request ID: ", requestId));
		    
		}
		
		
		
	
}

package com.schedulink.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.customer.dto.ApiResponse;
import com.schedulink.customer.dto.CustomerDTO;
import com.schedulink.customer.dto.MessageResponse;
import com.schedulink.customer.service.CustomerRegistrationService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("schedulink/api/customer/registration")
public class CustomerRegistrationController {
	
	
	@Autowired
	private CustomerRegistrationService customerRegistrationService;
	
	
	@PostMapping("/register")
	public ResponseEntity<?> createRegistrationSession(
	        @RequestBody CustomerDTO customerDto,
	        HttpSession httpSession) {

	    String sessionId = customerRegistrationService.createSession(customerDto);

	    httpSession.setAttribute("SESSION_ID", sessionId);
<<<<<<< HEAD

	    return ResponseEntity.status(201).body(new MessageResponse("Otp is send to your entered email"));
	}
	
	
	@PostMapping("/verify-otp/{otp}")
	public ResponseEntity<?> verifyOtp(
	        @PathVariable String otp,
	        HttpSession httpSession) {

	    
	    String sessionId = (String) httpSession.getAttribute("SESSION_ID");

	    if (sessionId == null) {
	        return ResponseEntity
	                .status(400)
	                .body(new MessageResponse("Session expired or invalid"));
	    }
=======
	    
	    return ResponseEntity
	    		.status(200)
	    		.body(new ApiResponse("Success",sessionId));

	    
	}
	
	
	@PostMapping("/verify-otp/{sessionId}/{otp}")
	public ResponseEntity<?> verifyOtp(
	        @PathVariable String otp,
	        @PathVariable String sessionId,
	        HttpSession httpSession) {

	    
	    
>>>>>>> 7432cf6 (schedulink final release)

	    String response=customerRegistrationService
	    		.verifyOtp(sessionId, otp);

	    httpSession.removeAttribute("SESSION_ID");
	    

	    return ResponseEntity
	    		.status(200)
	    		.body(new ApiResponse("Registration successfull", response));
	}

}

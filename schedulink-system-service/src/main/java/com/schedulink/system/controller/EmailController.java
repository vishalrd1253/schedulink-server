package com.schedulink.system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.system.dto.MessageResponse;
import com.schedulink.system.service.EmailService;

@RestController
@RequestMapping("schedulink/api/system/mail/service")
public class EmailController {
	
	@Autowired
	private EmailService emailService;
	
	
	@GetMapping("customer-registration-otp/{receiptant}/{otp}")
	public void sendCustomerRegistrationOtp(@PathVariable String receiptant, @PathVariable String otp) {
		emailService
		.sendRegistrationOtpEmail(receiptant, otp);
	}
	
	
	@PostMapping("/hospital/send-otp/{email}/{otp}")
    public ResponseEntity<MessageResponse> sendHospitalOtp(
            @PathVariable String email,
            @PathVariable String otp
    ) {

        emailService.sendHospitalRegistrationOtpEmail(email, otp);

        return ResponseEntity
                .ok(new MessageResponse("Hospital OTP sent successfully"));
    }
	
	
	@PostMapping("/consultant/send-otp/{email}/{otp}")
	public ResponseEntity<MessageResponse> sendConsultantOtp(@PathVariable String email, @PathVariable String otp){
		emailService.sendConsultantRegistrationOtpEmail(
	            email,
	            otp
	    );
		return ResponseEntity
				.status(200)
				.body(new MessageResponse("Consultant OTP sent successfully"));
	            
	}
	
	
	@PostMapping("/hospital/approval/{email}/{username}/{password}")
    public ResponseEntity<MessageResponse> sendHospitalApprovalMail(
            @PathVariable String email,
            @PathVariable String username,
            @PathVariable String password) {

        emailService.sendHospitalApprovalMail(email, username, password);

        return ResponseEntity.ok(
                new MessageResponse("Hospital approval mail sent successfully")
        );
    }
	
	
	
	
	@PostMapping("/consultant/approval/{email}/{username}/{password}")
    public ResponseEntity<MessageResponse> sendConsultantApprovalMail(
            @PathVariable String email,
            @PathVariable String username,
            @PathVariable String password) {

        emailService.sendConsultantApprovalMail(email, username, password);

        return ResponseEntity.ok(
                new MessageResponse("Consultant approval mail sent successfully")
        );
    }
	        
	
	

}

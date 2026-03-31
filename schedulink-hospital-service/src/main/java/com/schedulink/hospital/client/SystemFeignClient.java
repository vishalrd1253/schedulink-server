package com.schedulink.hospital.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.schedulink.hospital.dto.MessageResponse;

@FeignClient(name = "schedulink-system-service")
public interface SystemFeignClient {
	
	@PostMapping("schedulink/api/system/transaction/hospital/verify-slot/{bookingId}/{otp}")
	MessageResponse bookHospitalSlot(@PathVariable String bookingId, @PathVariable String otp);
	
	
	@PostMapping("schedulink/api/system/mail/service/hospital/send-otp/{email}/{otp}")
    ResponseEntity<MessageResponse> sendHospitalOtp(
            @PathVariable String email,
            @PathVariable String otp
    );
	
	
	
	@PostMapping("schedulink/api/system/mail/service/hospital/approval/{email}/{username}/{password}")
    ResponseEntity<MessageResponse> sendHospitalApprovalMail(
            @PathVariable String email,
            @PathVariable String username,
            @PathVariable String password);

}

package com.schedulink.consultant.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.schedulink.consultant.dto.MessageResponse;

@FeignClient(name = "schedulink-system-service")
public interface SystemFeignClient {
	
	
	@PostMapping("schedulink/api/system/mail/service/consultant/send-otp/{email}/{otp}")
	ResponseEntity<MessageResponse> sendConsultantOtp(@PathVariable String email, @PathVariable String otp);
	
	@PostMapping("schedulink/api/system/transaction/consultant/verify-slot/{bookingId}/{otp}")
	public ResponseEntity<MessageResponse> bookConsultantSlot(@PathVariable String bookingId, @PathVariable String otp);
	
	
	@PostMapping("schedulink/api/system/mail/service/consultant/approval/{email}/{username}/{password}")
    ResponseEntity<MessageResponse> sendConsultantApprovalMail(
            @PathVariable String email,
            @PathVariable String username,
            @PathVariable String password);
	
}

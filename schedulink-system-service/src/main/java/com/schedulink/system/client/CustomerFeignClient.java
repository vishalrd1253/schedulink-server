package com.schedulink.system.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.schedulink.system.dto.MessageResponse;

@FeignClient(name = "schedulink-customer-service")
public interface CustomerFeignClient {
		
	@PostMapping("schedulink/api/customer/verify-hospital-slot/{bookingId}")
	public ResponseEntity<MessageResponse> verifyHospitalSlot(@PathVariable String bookingId);
	
	@PostMapping("schedulink/api/customer/verify-consultant-slot/{bookingId}")
	ResponseEntity<MessageResponse> verifyConsultantSlot(@PathVariable String bookingId);
	
}

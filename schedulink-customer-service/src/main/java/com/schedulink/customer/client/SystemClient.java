package com.schedulink.customer.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.schedulink.customer.dto.ApiResponse;
import com.schedulink.customer.dto.ConsultantSlotReceiptDto;
import com.schedulink.customer.dto.CustomerConsultantSlotRequestDto;
import com.schedulink.customer.dto.CustomerHospitalSlotRequestDto;
import com.schedulink.customer.dto.HospitalSlotReceiptDto;


@FeignClient(name = "schedulink-system-service")
public interface SystemClient {
	
	
	@PostMapping("schedulink/api/system/transaction/hospital/book-slot")
	ApiResponse<HospitalSlotReceiptDto>	bookHospitalSlot(@RequestBody CustomerHospitalSlotRequestDto slotRequest);
	
	@GetMapping("schedulink/api/system/mail/service/customer-registration-otp/{receiptant}/{otp}")
	void sendCustomerRegistrationOtp(@PathVariable String receiptant, @PathVariable String otp);
	
	@PostMapping("schedulink/api/system/transaction/consultant/book-slot")
	ApiResponse<ConsultantSlotReceiptDto> bookConsultantSlot(@RequestBody CustomerConsultantSlotRequestDto slotRequest);
}

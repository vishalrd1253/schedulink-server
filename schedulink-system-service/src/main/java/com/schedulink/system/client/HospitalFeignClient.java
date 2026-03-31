package com.schedulink.system.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.schedulink.system.dto.ApiResponse;
import com.schedulink.system.dto.BookSlotRequestDto;
import com.schedulink.system.dto.BookedSlotDto;
import com.schedulink.system.dto.HospitalRequestResponseDto;
import com.schedulink.system.dto.MessageResponse;

@FeignClient(name = "schedulink-hospital-service")
public interface HospitalFeignClient {
	
	
	@GetMapping("/schedulink/api/hospital/request/get-all-pending-requests")
    ApiResponse<List<HospitalRequestResponseDto>> getPendingRequests();
	
	@GetMapping("/schedulink/api/hospital/request/get-request/{requestId}")
    ApiResponse<HospitalRequestResponseDto> getRequestById(@PathVariable String requestId);
	
	@PostMapping("/schedulink/api/hospital/request/reject-request-by-id/{requestId}")
    MessageResponse rejectRequest(@PathVariable String requestId);
	
	@PostMapping("/schedulink/api/hospital/request/approve-request-by-id/{requestId}")
    ApiResponse<String> approveRequest(@PathVariable String requestId);
	
	@PostMapping("schedulink/api/hospital/booking/book-slot")
    ApiResponse<BookedSlotDto> bookSlot(@RequestBody BookSlotRequestDto request);
	
	
}

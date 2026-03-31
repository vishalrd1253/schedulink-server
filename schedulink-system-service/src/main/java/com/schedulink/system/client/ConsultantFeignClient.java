package com.schedulink.system.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.schedulink.system.dto.ApiResponse;
import com.schedulink.system.dto.BookSlotRequestDto;
import com.schedulink.system.dto.ConsultantBookedSlotDto;
import com.schedulink.system.dto.ConsultantRequestDto;


@FeignClient(name = "schedulink-consultant-service")
public interface ConsultantFeignClient {
	@PostMapping("schedulink/api/consultant/service/slot/book")
	ApiResponse<ConsultantBookedSlotDto> bookSlot(@RequestBody BookSlotRequestDto request);
	
	@GetMapping("schedulink/api/consultant/request/get-all-pending-requests")
	ApiResponse<List<ConsultantRequestDto>>	getAllPendingRequests();
	
	
	@PostMapping("schedulink/api/consultant/request/approve-request/{requestId}")
	ResponseEntity<String> approveRequestById(@PathVariable String requestId);
}

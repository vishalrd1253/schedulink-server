package com.schedulink.system.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.system.dto.ApiResponse;
import com.schedulink.system.dto.ConsultantBookingDto;
import com.schedulink.system.dto.ConsultantRequestDto;
import com.schedulink.system.dto.ConsultantResponseDto;
import com.schedulink.system.dto.ConsultantSlotReceiptDto;
import com.schedulink.system.dto.CustomerConsultantSlotRequestDto;
import com.schedulink.system.dto.MessageResponse;
import com.schedulink.system.service.SystemAdminToConsultantService;

@RestController
@RequestMapping("schedulink/api/system/transaction/consultant")
public class ConsultantTransactionController {
	
	@Autowired
	private SystemAdminToConsultantService systemAdminToConsultantService;
	
	
	
	@GetMapping("get-all-pending-requests")
	public ResponseEntity<ApiResponse<List<ConsultantRequestDto>>> getAllPendingRequests(){
		List<ConsultantRequestDto> response=
				systemAdminToConsultantService
				.getAllpendingRequests();
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	
	@PostMapping("approve-request")
	public ResponseEntity<ApiResponse<String>> approveRequest(@RequestBody ConsultantRequestDto consultantRequestDto){
		String response=systemAdminToConsultantService
				.approveConsultantRequest(consultantRequestDto);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success",response));
		
	}
	
	
	@PostMapping("book-slot")
	public ResponseEntity<?> bookConsultantSlot(@RequestBody CustomerConsultantSlotRequestDto slotRequest){
		Optional<ConsultantSlotReceiptDto> receipt=
				systemAdminToConsultantService
				.bookSlot(slotRequest);
		
		if(receipt.isEmpty()) {
			return ResponseEntity
					.status(400)
					.body(
						new MessageResponse("Booking Failed"));
		}
		
		return ResponseEntity
				.status(200)
				.body(
					new ApiResponse("Booking successfull", 
							receipt.get()));
	}
	
	
	@PostMapping("verify-slot/{bookingId}/{otp}")
	public ResponseEntity<MessageResponse> bookConsultantSlot(@PathVariable String bookingId, @PathVariable String otp){
		systemAdminToConsultantService
		.verifyConsultantSlot(bookingId, otp);
		return ResponseEntity
				.status(200)
				.body(new MessageResponse("Slot verified"));
				
	}
	
	@GetMapping("get-active-consultants")
	public ResponseEntity<ApiResponse<List<ConsultantResponseDto>>> getAllConsultants(){
		List<ConsultantResponseDto> response=
				systemAdminToConsultantService
				.getallConsultants();
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	@GetMapping("get-all-transactions")
	public ResponseEntity<ApiResponse<List<ConsultantBookingDto>>> getAllTransactions(){
		List<ConsultantBookingDto> response=
				systemAdminToConsultantService
				.getAllTransactions();
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	
}

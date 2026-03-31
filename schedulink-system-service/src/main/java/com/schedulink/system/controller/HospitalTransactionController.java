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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.system.dto.ApiResponse;
import com.schedulink.system.dto.CustomerHospitalSlotRequestDto;
import com.schedulink.system.dto.HospitalBookingDto;
import com.schedulink.system.dto.HospitalResponseDto;
import com.schedulink.system.dto.HospitalSlotReceiptDto;
import com.schedulink.system.dto.MessageResponse;
import com.schedulink.system.service.SystemAdminToHospitalService;

@RestController
@RequestMapping("schedulink/api/system/transaction/hospital")
public class HospitalTransactionController {
		
		@Autowired
		private SystemAdminToHospitalService systemAdminToHospitalService;
		
		
		@PostMapping("book-slot")
		public ResponseEntity<?> bookHospitalSlot(@RequestBody CustomerHospitalSlotRequestDto slotRequest){
			Optional<HospitalSlotReceiptDto> receipt=
					systemAdminToHospitalService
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
		public ResponseEntity<MessageResponse> bookHospitalSlot(@PathVariable String bookingId, @PathVariable String otp){
			systemAdminToHospitalService
			.verifyHospitalSlot(bookingId, otp);
			return ResponseEntity
					.status(200)
					.body(new MessageResponse("Slot verified"));
					
		}
		
		
		
		
		@GetMapping("get-active-hospitals")
		public ResponseEntity<ApiResponse<List<HospitalResponseDto>>> getAllHospitals(){
			List<HospitalResponseDto> hos=systemAdminToHospitalService
					.getAllActiveHospitals();
			
			return ResponseEntity
					.status(200)
					.body(new ApiResponse("Success", hos));
		}
		
		@GetMapping("get-hospital-transactions")
		public ResponseEntity<ApiResponse<List<HospitalBookingDto>>> getAllTransactions(){
			List<HospitalBookingDto> response=
					systemAdminToHospitalService
					.getAllTransactions();
			return ResponseEntity
					.status(200)
					.body(new ApiResponse("Success", response));
		}
		
		
	
}

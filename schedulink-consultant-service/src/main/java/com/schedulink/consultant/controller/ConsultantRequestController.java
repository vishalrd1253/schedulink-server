package com.schedulink.consultant.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.consultant.dto.ApiResponse;
import com.schedulink.consultant.dto.ConsultantRequestDto;
import com.schedulink.consultant.dto.MessageResponse;
import com.schedulink.consultant.service.ConsultantRequestService;

@RestController
@RequestMapping("schedulink/api/consultant/request")
public class ConsultantRequestController {

    private final RegistrationController registrationController;
	
	
	
		@Autowired
		private ConsultantRequestService consultantRequestService;


    ConsultantRequestController(RegistrationController registrationController) {
        this.registrationController = registrationController;
    }
		
		
		@GetMapping("get-all-pending-requests")
		public ResponseEntity<?> getAllPendingRequests(){
			List<ConsultantRequestDto> response=consultantRequestService
													.getAllPendingRequests();
			return ResponseEntity
					.status(200)
					.body(new ApiResponse(response.size()+" pending requests fetched successfully", response));
		}
		
		
		@PostMapping("reject-request/{requestId}")
		public ResponseEntity<MessageResponse> rejectRequestById(@PathVariable String requestId){
			Optional<Boolean> response=consultantRequestService
											.rejectRequestById(requestId);
			if(response.isEmpty()) {
				return ResponseEntity
						.status(404)
						.body(new MessageResponse("Request Id not found"));
			}
			if(!response.get()) {
				return ResponseEntity
						.status(400)
						.body(new MessageResponse("This request cannot be rejected"));
			}
			return ResponseEntity
					.status(400)
					.body(new MessageResponse("Request rejectted successfully"));
		}
		
		
		@PostMapping("approve-request/{requestId}")
		public ResponseEntity<?> approveRequestById(@PathVariable String requestId){
			Optional<String> response=consultantRequestService
											.approveRequestById(requestId);
			if(response.isEmpty()) {
				return ResponseEntity
						.status(400)
						.body(new MessageResponse("Request already approved"));
			}
			return ResponseEntity
					.status(200)
					.body(new ApiResponse("Request approved successfully", response.get()));
			
		}
		
		
		
		
}

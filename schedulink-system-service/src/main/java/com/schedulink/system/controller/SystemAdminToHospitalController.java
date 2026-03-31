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
import com.schedulink.system.dto.HospitalApproveDto;
import com.schedulink.system.dto.HospitalRequestResponseDto;
import com.schedulink.system.dto.MessageResponse;
import com.schedulink.system.service.SystemAdminToHospitalService;

@RestController
@RequestMapping("schedulink/api/admin/hospital")
public class SystemAdminToHospitalController {
	
	@Autowired
	private SystemAdminToHospitalService systemAdminToHospitalService;
	
	
	@GetMapping("/get-all-pending-requests")
	public ResponseEntity<ApiResponse<List<HospitalRequestResponseDto>>> getPendingRequests() {

	    List<HospitalRequestResponseDto> response=systemAdminToHospitalService.fetchPendingRequests();
	  
	    return ResponseEntity.status(200).body(new ApiResponse(response.size()+" pending hospital requests fetched successfully", response));
	}
	
	
	
	@GetMapping("/request/{requestId}")
	public ResponseEntity<?> getRequest(@PathVariable String requestId) {

	    Optional<HospitalRequestResponseDto> optionalResponse = systemAdminToHospitalService.getRequestById(requestId);
	            

	    if (optionalResponse.isEmpty()) {
	        return ResponseEntity.status(404).body(new MessageResponse("Invalid Request Id"));
	    }

	    return ResponseEntity.status(200).body(new ApiResponse("Request retrieved successfully", optionalResponse.get()));
	}
	
	
	@PostMapping("request/reject-request/{requestId}")
	public ResponseEntity<MessageResponse> rejectRequest(@PathVariable String requestId) {

	    Optional<String> response = systemAdminToHospitalService.rejectRequest(requestId);

	    if (response.isEmpty()) {
	        return ResponseEntity.status(404).body(new MessageResponse("Invalid Request Id or cannot be rejected"));
	                
	    }
	    return ResponseEntity.status(200).body(new MessageResponse("Request rejected successfully"));
	}
	
	
	@PostMapping("request/approve-request")
	public ResponseEntity<?> approveRequest(@RequestBody HospitalApproveDto hospitalApproveDto) {

	    Optional<String> optionalUid = systemAdminToHospitalService.approveRequest(hospitalApproveDto);

	    if (optionalUid.isEmpty()) {
	        return ResponseEntity.status(404).body(new MessageResponse("Invalid Request Id"));
	                
	    }

	    return ResponseEntity.status(200).body(new ApiResponse("Hospital request approved successfully", optionalUid.get()));
	}

	
}

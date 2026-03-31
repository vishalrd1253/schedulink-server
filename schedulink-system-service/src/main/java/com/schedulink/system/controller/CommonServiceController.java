package com.schedulink.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.system.dto.ApiResponse;
import com.schedulink.system.dto.ComplaintDto;
import com.schedulink.system.dto.MessageResponse;
import com.schedulink.system.service.CommonService;

@RestController
@RequestMapping("schedulink/api/common/service")
public class CommonServiceController {
		
	
	@Autowired
	private CommonService commonService;
	
	
	@PostMapping("submit-complaint")
	public ResponseEntity<MessageResponse> submitComplaint(@RequestBody ComplaintDto complaintDto){
		commonService
		.createComplaint(complaintDto);
		return ResponseEntity
				.status(200)
				.body(new MessageResponse("Complaint submitted successfully"));
	}
	
	
	@GetMapping("get-all-complaints")
	public ResponseEntity<ApiResponse<List<ComplaintDto>>> getAllComplaints(){
		List<ComplaintDto> complaintDtos=
				commonService
				.getAllComplaints();
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success",complaintDtos));
	}
}

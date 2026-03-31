package com.schedulink.system.service;

import java.util.List;

import com.schedulink.system.dto.ComplaintDto;

public interface CommonService {
	void createComplaint(ComplaintDto complaintDto);
	List<ComplaintDto> getAllComplaints();
}

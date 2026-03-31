package com.schedulink.system.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netflix.discovery.converters.Auto;
import com.schedulink.system.dao.ServicesDao;
import com.schedulink.system.dto.ComplaintDto;
import com.schedulink.system.entity.Complaint;

@Service
public class CommonServiceImpl implements CommonService{
	
	
	@Autowired
	private ServicesDao servicesDao;
	
	@Autowired
	private ModelMapper mapper;
	
	
	@Override
	public void createComplaint(ComplaintDto complaintDto) {
		servicesDao
		.saveComplaint(mapper.map(complaintDto, Complaint.class));
	}
	
	@Override
	public List<ComplaintDto> getAllComplaints(){
		return servicesDao
				.getAllComplaints()
				.stream()
				.map(e->mapper.map(e, ComplaintDto.class))
				.toList();
	}

}

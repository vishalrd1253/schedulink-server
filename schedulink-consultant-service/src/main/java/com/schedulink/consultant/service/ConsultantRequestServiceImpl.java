package com.schedulink.consultant.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.consultant.client.SystemFeignClient;
import com.schedulink.consultant.dao.ConsultantDao;
import com.schedulink.consultant.dao.ConsultantRequestDao;
import com.schedulink.consultant.dto.ConsultantRequestDto;
import com.schedulink.consultant.entity.Consultant;
import com.schedulink.consultant.entity.ConsultantRequest;
import com.schedulink.consultant.util.PasswordGenerator;
import com.schedulink.consultant.util.PasswordUtil;

@Service
public class ConsultantRequestServiceImpl implements ConsultantRequestService{
		
		@Autowired
		private ConsultantRequestDao consultantRequestDao;
		
		@Autowired
		private ConsultantDao consultantDao;
		
		@Autowired
		private ModelMapper mapper;
		
		@Autowired
		private SystemFeignClient systemFeignClient;
		
		
		@Override
		public boolean isRequestIdValid(String requestId) {
			return consultantRequestDao.isrequestIdValid(requestId);
		}
		
		@Override
		public Optional<ConsultantRequestDto> getRequestById(String requestId){
			Optional<ConsultantRequest> optionalRequest=consultantRequestDao
															.getRequestById(requestId);
			if(optionalRequest.isEmpty()) {
				return Optional.empty();
			}
			ConsultantRequestDto request=ConsultantRequestDto
											.builder()
											.requestId(optionalRequest.get().getRequestId())
											.name(optionalRequest.get().getName())
											.address(optionalRequest.get().getAddress())
											.pincode(optionalRequest.get().getPincode())
											.createdAt(optionalRequest.get().getCreatedAt())
											.email(optionalRequest.get().getEmail())
											.specialization(optionalRequest.get().getSpecialization())
											.status(optionalRequest.get().getStatus())
											.qualifications(new ArrayList<>(optionalRequest.get().getQualifications()))
											.build();
			return Optional.of(request);
		}
		
		
		@Override
		public Optional<String> getRequestStatus(String requestId){
			Optional<ConsultantRequest> request=consultantRequestDao
													.getRequestById(requestId);
			if(request.isEmpty()) {
				return Optional.empty();
			}
			return Optional.of(request.get().getStatus());
		}
		
		
		@Override
		public List<ConsultantRequestDto> getAllPendingRequests(){
			List<ConsultantRequestDto> requests=consultantRequestDao
													.getAllPendingRequests()
													.stream()
													.map(e->{
														return ConsultantRequestDto
																.builder()
																.requestId(e.getRequestId())
																.name(e.getName())
																.address(e.getAddress())
																.pincode(e.getPincode())
																.createdAt(e.getCreatedAt())
																.email(e.getEmail())
																.specialization(e.getSpecialization())
																.status(e.getStatus())
																.qualifications(new ArrayList<>(e.getQualifications()))
																.build();
													})
													.toList();
			return requests;
		}
		
		
		@Override
		public Optional<Boolean> rejectRequestById(String requestId) {
			Optional<ConsultantRequest> optionalRequest=consultantRequestDao
															.getRequestById(requestId);
			if(optionalRequest.isEmpty()) {
				return Optional.empty();
			}
			ConsultantRequest request=optionalRequest.get();
			if(request.getStatus().equalsIgnoreCase("APPROVED")){
				return Optional.of(false);
			}
			request.setStatus("REJECTED");
			consultantRequestDao
				.updateRequest(request);
			return Optional.of(true);
		}
		
		@Override
		public Optional<String> approveRequestById(String requestId){
			Optional<ConsultantRequest> optionalRequest=consultantRequestDao
															.getRequestById(requestId);
			if(optionalRequest.isEmpty()) {
				return Optional.empty();
			}
			ConsultantRequest request=optionalRequest.get();
			if(request.getStatus().equalsIgnoreCase("APPROVED")) {
				return Optional.empty();
			}
			
			
			//generate and hash the password here..
			
			String password=
					PasswordGenerator
					.generatePassword(10);
			String hashedPassword=
					PasswordUtil
					.encode(password);
			
			Consultant consultant=Consultant
									.builder()
									.email(request.getEmail())
									.name(request.getName())
									.address(request.getAddress())
									.password(hashedPassword)
									.pincode(request.getPincode())
									.qualifications(new ArrayList<>(request.getQualifications()))
									.specialization(request.getSpecialization())
									.build();
			
			Consultant savedConsultant=consultantDao.saveConsultant(consultant);
			//send email here...
			
			
			systemFeignClient
			.sendConsultantApprovalMail(savedConsultant.getEmail(), savedConsultant.getConsultantId(), password);
			
			request.setStatus("APPROVED");
			consultantRequestDao.updateRequest(request);
			
			return Optional.of(savedConsultant.getConsultantId());
			
		}
}

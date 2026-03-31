package com.schedulink.consultant.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.consultant.dto.ConsultantRequestDto;
import com.schedulink.consultant.entity.ConsultantRequest;
import com.schedulink.consultant.repository.ConsultantRequestRepository;

@Repository
public class ConsultantRequestDaoImpl implements ConsultantRequestDao{
	
	
		@Autowired
		private ConsultantRequestRepository consultantRequestRepository;
		
		@Override
		public boolean isrequestIdValid(String requestId) {
			return consultantRequestRepository.existsById(requestId);
		}
		
		@Override
		public Optional<ConsultantRequest> getRequestById(String requestId){
			return consultantRequestRepository.findById(requestId);
		}
		
		
		@Override
		public ConsultantRequest saveRequest(ConsultantRequest request) {
			return consultantRequestRepository.save(request);
		}
		
		
		@Override
		public ConsultantRequest updateRequest(ConsultantRequest request) {
			return consultantRequestRepository.save(request);
		}
		
		
		@Override
		public void deleteRequestById(String requestId) {
			consultantRequestRepository.deleteById(requestId);
		}
		
		@Override
		public List<ConsultantRequest> getAllPendingRequests(){
			return consultantRequestRepository.findByStatus("PENDING");
		}
}


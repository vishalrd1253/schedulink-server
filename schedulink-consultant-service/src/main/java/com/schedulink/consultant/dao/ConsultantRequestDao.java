package com.schedulink.consultant.dao;

import java.util.List;
import java.util.Optional;

import com.schedulink.consultant.entity.ConsultantRequest;

public interface ConsultantRequestDao {
	boolean isrequestIdValid(String requestId);
	Optional<ConsultantRequest> getRequestById(String requestId);
	ConsultantRequest saveRequest(ConsultantRequest request);
	ConsultantRequest updateRequest(ConsultantRequest request);
	void deleteRequestById(String requestId);
	List<ConsultantRequest> getAllPendingRequests();
}

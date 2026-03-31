package com.schedulink.consultant.service;

import java.util.List;
import java.util.Optional;

import com.schedulink.consultant.dto.ConsultantRequestDto;

public interface ConsultantRequestService {
	boolean isRequestIdValid(String requestId);
	Optional<ConsultantRequestDto> getRequestById(String requestId);
	Optional<String> getRequestStatus(String requestId);
	List<ConsultantRequestDto> getAllPendingRequests();
	Optional<Boolean> rejectRequestById(String requestId);
	Optional<String> approveRequestById(String requestId);
}

package com.schedulink.system.service;

import java.util.List;
import java.util.Optional;

import com.schedulink.system.dto.CustomerHospitalSlotRequestDto;
import com.schedulink.system.dto.HospitalApproveDto;
import com.schedulink.system.dto.HospitalBookingDto;
import com.schedulink.system.dto.HospitalRequestResponseDto;
import com.schedulink.system.dto.HospitalResponseDto;
import com.schedulink.system.dto.HospitalSlotReceiptDto;

public interface SystemAdminToHospitalService {
	List<HospitalRequestResponseDto> fetchPendingRequests();
	Optional<HospitalRequestResponseDto> getRequestById(String requestId);
	Optional<String> rejectRequest(String requestId);
	Optional<String> approveRequest(HospitalApproveDto hospitalApproveDto);
	Optional<HospitalSlotReceiptDto> bookSlot(CustomerHospitalSlotRequestDto request);
	void verifyHospitalSlot(String bookingId, String otp);
	List<HospitalResponseDto> getAllActiveHospitals();
	List<HospitalBookingDto> getAllTransactions();
}

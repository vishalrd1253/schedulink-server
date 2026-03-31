package com.schedulink.system.service;

import java.util.List;
import java.util.Optional;

import com.schedulink.system.dto.ConsultantBookingDto;
import com.schedulink.system.dto.ConsultantRequestDto;
import com.schedulink.system.dto.ConsultantResponseDto;
import com.schedulink.system.dto.ConsultantSlotReceiptDto;
import com.schedulink.system.dto.CustomerConsultantSlotRequestDto;

public interface SystemAdminToConsultantService {
	Optional<ConsultantSlotReceiptDto> bookSlot(CustomerConsultantSlotRequestDto request);
	void verifyConsultantSlot(String bookingId, String otp);
	List<ConsultantRequestDto> getAllpendingRequests();
	String approveConsultantRequest(ConsultantRequestDto consultantRequestDto);
	List<ConsultantResponseDto> getallConsultants();
	List<ConsultantBookingDto> getAllTransactions();
}

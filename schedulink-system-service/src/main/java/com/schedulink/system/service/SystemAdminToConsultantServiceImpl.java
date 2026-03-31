package com.schedulink.system.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.system.client.ConsultantFeignClient;
import com.schedulink.system.client.CustomerFeignClient;
import com.schedulink.system.dao.ConsultantBookingDao;
import com.schedulink.system.dao.ServicesDao;
import com.schedulink.system.dto.BookSlotRequestDto;
import com.schedulink.system.dto.ConsultantBookedSlotDto;
import com.schedulink.system.dto.ConsultantBookingDto;
import com.schedulink.system.dto.ConsultantRequestDto;
import com.schedulink.system.dto.ConsultantResponseDto;
import com.schedulink.system.dto.ConsultantSlotReceiptDto;
import com.schedulink.system.dto.CustomerConsultantSlotRequestDto;
import com.schedulink.system.entity.Consultant;
import com.schedulink.system.entity.ConsultantBooking;

import feign.FeignException;

@Service
public class SystemAdminToConsultantServiceImpl implements SystemAdminToConsultantService{
		
	@Autowired
	private ConsultantBookingDao consultantBookingDao;
	
	@Autowired
	private ConsultantFeignClient consultantFeignClient;
	
	@Autowired
	private CustomerFeignClient customerFeignClient;
	
	@Autowired
	private ServicesDao servicesDao;
	
	@Autowired
	private ModelMapper mapper;
	
	
	
	@Override
	public List<ConsultantRequestDto> getAllpendingRequests(){
		try {
			return consultantFeignClient
					.getAllPendingRequests()
					.getData();
		}catch (Exception e) {
			throw new RuntimeException("Server error");
		}
	}
	
	
	@Override
	public String approveConsultantRequest(ConsultantRequestDto consultantRequestDto) {
		String response=consultantFeignClient
						.approveRequestById(consultantRequestDto.getRequestId())
						.getBody();
		Consultant consultant=
				Consultant
				.builder()
				.email(consultantRequestDto.getEmail())
				.name(consultantRequestDto.getName())
				.requestId(consultantRequestDto.getRequestId())
				.userId(response)
				.build();
		servicesDao.saveConsultant(consultant);
		return response;
	}
	
	
	@Override
	public Optional<ConsultantSlotReceiptDto> bookSlot(CustomerConsultantSlotRequestDto request){
		BookSlotRequestDto slotRequest=
    			BookSlotRequestDto
    			.builder()
    			.email(request.getUserEmail())
    			.slotId(request.getSlotId())
    			.userName(request.getUserName())
    			.build();
		try {
			ConsultantBookedSlotDto response = consultantFeignClient.bookSlot(slotRequest).getData();
			
			ConsultantBooking txn=
					consultantBookingDao
					.saveTxn(ConsultantBooking
					.builder()
					.bookingId(response.getBookingId())
					.consultantEmail(response.getEmail())
					.customerId(request.getUserEmail())
					.price(response.getPrice())
					.slotId(response.getSlotId())
					.status(response.getStatus())
					.build());
			
			ConsultantSlotReceiptDto receipt=
					ConsultantSlotReceiptDto
					.builder()
					.bookingId(txn.getBookingId())
					.consultantAddress(request.getConsultantAddress())
					.consultantEmail(response.getEmail())
					.consultantName(response.getName())
					.date(response.getDate())
					.otp(txn.getOtp())
					.price(txn.getPrice())
					.slotId(txn.getSlotId())
					.startTime(response.getStartTime())
					.status(response.getStatus())
					.build();
			
			return Optional.of(receipt);
			
		} catch (FeignException.BadRequest e) {
            
            return Optional.empty();

        } catch (FeignException e) {
            
            return Optional.empty();
        }
	}
	
	
	
	
	@Override
	public void verifyConsultantSlot(String bookingId, String otp) {
		
		Optional<ConsultantBooking> optionalConsultantBooking=
				consultantBookingDao
				.getConsultantBookingByBookingId(bookingId);
		if(optionalConsultantBooking.isEmpty()) {
			throw new RuntimeException("Invalid booking id");
		}
		
		
		String originalOtp=
				optionalConsultantBooking
				.get()
				.getOtp();
		if(!otp.trim().equals(originalOtp.trim())) {
			throw new RuntimeException("Verification failed");
		}
		
		
		try {
			customerFeignClient
			.verifyConsultantSlot(bookingId);
		} catch (FeignException e) {
			throw new RuntimeException("Server error");
		}
		
		
		ConsultantBooking consultantBooking=
				optionalConsultantBooking
				.get();
		consultantBooking
		.setStatus("VERIFIED");
		
		consultantBookingDao
		.updateTxn(consultantBooking);
		
				
	}
	
	
	@Override
	public List<ConsultantResponseDto> getallConsultants(){
		return servicesDao
				.getAllConsultants()
				.stream()
				.map(e->mapper.map(e, ConsultantResponseDto.class))
				.toList();
	}
	
	
	@Override
	public List<ConsultantBookingDto> getAllTransactions(){
		return consultantBookingDao
				.getAllBookings()
				.stream()
				.map(e->mapper.map(e, ConsultantBookingDto.class))
				.toList();
	}
	
	
}

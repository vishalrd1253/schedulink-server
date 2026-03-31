package com.schedulink.system.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.system.client.CustomerFeignClient;
import com.schedulink.system.client.HospitalFeignClient;
import com.schedulink.system.dao.HospitalBookingDao;
import com.schedulink.system.dao.ServicesDao;
import com.schedulink.system.dto.ApiResponse;
import com.schedulink.system.dto.BookSlotRequestDto;
import com.schedulink.system.dto.BookedSlotDto;
import com.schedulink.system.dto.CustomerHospitalSlotRequestDto;
import com.schedulink.system.dto.HospitalApproveDto;
import com.schedulink.system.dto.HospitalBookingDto;
import com.schedulink.system.dto.HospitalRequestResponseDto;
import com.schedulink.system.dto.HospitalResponseDto;
import com.schedulink.system.dto.HospitalSlotReceiptDto;
import com.schedulink.system.dto.MessageResponse;
import com.schedulink.system.entity.Hospital;
import com.schedulink.system.entity.HospitalBooking;

import feign.FeignException;

@Service
public class SystemAdminToHospitalServiceImpl implements SystemAdminToHospitalService{
	
	
		@Autowired
		private HospitalFeignClient hospitalFeignClient;
		
		@Autowired
		private CustomerFeignClient customerFeignClient;
		
		@Autowired 
		private HospitalBookingDao hospitalBookingDao;
		
		@Autowired
		private ServicesDao servicesDao;
		
		@Autowired
		private ModelMapper mapper;
		
		
		
		
		@Override
		public List<HospitalRequestResponseDto> fetchPendingRequests() {
	        return hospitalFeignClient.getPendingRequests().getData();
	    }
		
		@Override
		public Optional<HospitalRequestResponseDto> getRequestById(String requestId) {
	
		    try {
		    	
		        ApiResponse<HospitalRequestResponseDto> response = hospitalFeignClient.getRequestById(requestId);
		                
		        return Optional.of(response.getData());
		        
		    } catch (FeignException.NotFound e) {
		        return Optional.empty(); 
		    }
		}
		
		
		@Override
		public Optional<String> rejectRequest(String requestId) {
	
		    try {
		        MessageResponse response = hospitalFeignClient.rejectRequest(requestId);
		                
		        return Optional.of(response.getMessage());
		        
		    } catch (FeignException.NotFound e) {
		        return Optional.empty();
		    }    
	
		}
		
		
		
		@Override
		public Optional<String> approveRequest(HospitalApproveDto hospitalApproveDto) {
	
		    try {
		        ApiResponse<String> response = hospitalFeignClient.approveRequest(hospitalApproveDto.getRequestId());
		        Hospital hospital=
		        		Hospital
		        		.builder()
		        		.email(hospitalApproveDto.getEmail())
		        		.name(hospitalApproveDto.getName())
		        		.requestId(hospitalApproveDto.getRequestId())
		        		.userId(response.getData())
		        		.build();
		        servicesDao
		        .saveHospital(hospital);
		        return Optional.of(response.getData());
		    } catch (FeignException.NotFound e) {
		        return Optional.empty();
		    }
		        
		}
		
		
		@Override
		public Optional<HospitalSlotReceiptDto> bookSlot(CustomerHospitalSlotRequestDto request) {

	        try {
	        	
	        	BookSlotRequestDto slotRequest=
	        			BookSlotRequestDto
	        			.builder()
	        			.email(request.getUserEmail())
	        			.slotId(request.getSlotId())
	        			.userName(request.getUserName())
	        			.build();
	        	
	        	BookedSlotDto response = hospitalFeignClient.bookSlot(slotRequest).getData();
	        	
	        	HospitalBooking txn=
	        			hospitalBookingDao.saveTxn(
	        					HospitalBooking
	    	        			.builder()
	    	        			.bookingId(response.getBookingId())
	    	        			.customerId(response.getUserEmail())
	    	        			.hospitalEmail(request.getHospitalEmail())
	    	        			.price(response.getPrice())
	    	        			.slotId(response.getSlotId())
	    	        			.status(response.getStatus())
	    	        			.build());
	        	
	        	HospitalSlotReceiptDto receipt=
	        			HospitalSlotReceiptDto
	        			.builder()
	        			.bookingId(txn.getBookingId())
	        			.date(response.getDate())
	        			.doctorName(response.getDoctorName())
	        			.hospitalAddress(request.getHospitalAddress())
	        			.hospitalEmail(txn.getHospitalEmail())
	        			.hospitalName(request.getHospitalName())
	        			.otp(txn.getOtp())
	        			.slotId(txn.getSlotId())
	        			.speciality(response.getSpeciality())
	        			.startTime(response.getStartTime())
	        			.status(txn.getStatus())
	        			.type(response.getType())
	        			.price(response.getPrice())
	        			.build();
	        	
	            return Optional.of(receipt);

	        } catch (FeignException.BadRequest e) {
	            
	            return Optional.empty();

	        } catch (FeignException e) {
	            
	            return Optional.empty();
	        }
	    }
	
		
		
		
		
		
		@Override
		public void verifyHospitalSlot(String bookingId, String otp) {
			Optional<HospitalBooking> optionalHospitalBooking=
					hospitalBookingDao
					.getHospitalBookingByBookingId(bookingId);
			if(optionalHospitalBooking.isEmpty()) {
				throw new RuntimeException("Invalid booking id");
			}
			
			
			String originalOtp=
					optionalHospitalBooking
					.get()
					.getOtp();
			if(!otp.equalsIgnoreCase(originalOtp)) {
				throw new RuntimeException("Verification failed");
			}
			
			try {
				customerFeignClient
				.verifyHospitalSlot(bookingId);
			} catch (Exception e) {
				throw new RuntimeException("Server error");
			}
			
			HospitalBooking hospitalBooking=
					optionalHospitalBooking
					.get();
			hospitalBooking
			.setStatus("VERIFIED");
			
			hospitalBookingDao
			.updateTxn(hospitalBooking);
			
					
		}
		
		
		@Override
		public List<HospitalResponseDto> getAllActiveHospitals(){
			return servicesDao
					.getAllHospitals()
					.stream()
					.map(e->mapper.map(e, HospitalResponseDto.class))
					.toList();
		}
		
		
		@Override
		public List<HospitalBookingDto> getAllTransactions(){
			return hospitalBookingDao
					.getAllBookings()
					.stream()
					.map(e->mapper.map(e, HospitalBookingDto.class))
					.toList();
		}
	
}

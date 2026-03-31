package com.schedulink.customer.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.schedulink.customer.dto.ApiResponse;
import com.schedulink.customer.dto.CustomerHospitalSlotRequestDto;
import com.schedulink.customer.dto.DoctorResponseDto;
import com.schedulink.customer.dto.EmergencySlotDto;
import com.schedulink.customer.dto.HospitalOverviewDto;
import com.schedulink.customer.dto.HospitalSlotReceiptDto;
import com.schedulink.customer.dto.MessageResponse;
import com.schedulink.customer.dto.ReviewDto;
import com.schedulink.customer.dto.TimeSlotDto;

@FeignClient(name = "schedulink-hospital-service")
public interface HospitalFeignClient {

    @PostMapping("/schedulink/api/hospital/service/review/{hospitalEmail}")
    MessageResponse addReview(
            @PathVariable String hospitalEmail,
            @RequestBody ReviewDto reviewDto
    );
    
    
    @GetMapping("/schedulink/api/hospital/service/get-doctors/{emailId}")
    ApiResponse<List<DoctorResponseDto>> getDoctors(@PathVariable String emailId);
    
    
    @GetMapping("/schedulink/api/hospital/service/get-all-hospitals")
    ApiResponse<List<HospitalOverviewDto>> getAllHospitals();
    
    @GetMapping("/schedulink/api/hospital/booking/slots/{doctorId}/{date}")
    ApiResponse<List<TimeSlotDto>> getScheduleSlots(
            @PathVariable Long doctorId,
            @PathVariable String date
    );
    
    
    @GetMapping("schedulink/api/hospital/booking/get-emergency-slots/{address}")
    ApiResponse<List<EmergencySlotDto>> getEmergencySlots(@PathVariable String address);
    
    @GetMapping("schedulink/api/hospital/booking/get-slot-details/{slotId}")
	ApiResponse<Double> getSlotPrice(@PathVariable Long slotId);
    
    
}

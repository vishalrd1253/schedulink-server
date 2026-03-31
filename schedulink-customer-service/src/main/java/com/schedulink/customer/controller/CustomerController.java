package com.schedulink.customer.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.customer.dto.ApiResponse;
import com.schedulink.customer.dto.BookSlotRequestDto;
import com.schedulink.customer.dto.BookedSlotDto;
import com.schedulink.customer.dto.ConsultantAppointmentResponseDto;
import com.schedulink.customer.dto.ConsultantPastAppointmentResponseDto;
import com.schedulink.customer.dto.ConsultantSlotReceiptDto;
import com.schedulink.customer.dto.CustomerAdminDto;
import com.schedulink.customer.dto.CustomerConsultantSlotRequestDto;
import com.schedulink.customer.dto.CustomerDetailsDto;
import com.schedulink.customer.dto.CustomerHospitalSlotRequestDto;
import com.schedulink.customer.dto.CustomerLoginDto;
import com.schedulink.customer.dto.CustomerTransactionDto;
import com.schedulink.customer.dto.DoctorResponseDto;
import com.schedulink.customer.dto.EmergencySlotDto;
import com.schedulink.customer.dto.HospitalAppointmentDto;
import com.schedulink.customer.dto.HospitalOverviewDto;
import com.schedulink.customer.dto.HospitalSlotReceiptDto;
import com.schedulink.customer.dto.MessageResponse;
import com.schedulink.customer.dto.PastAppointmentDto;
import com.schedulink.customer.dto.ReviewDto;
import com.schedulink.customer.dto.TimeSlotDto;
import com.schedulink.customer.service.CustomerService;

@RestController
@RequestMapping("schedulink/api/customer")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	
	@PostMapping("login")
	public ResponseEntity<?> customerLogin(@RequestBody CustomerLoginDto loginDto){
		boolean response=customerService
								.loginAuth(loginDto.getEmail(),
										loginDto.getPassword());
		if(!response) {
			return ResponseEntity
					.status(400)
					.body(new MessageResponse("Invalid Credentials"));
		}
		
		return ResponseEntity
				.status(200)
				.body(new ApiResponse(
						"Login Successfull",
						loginDto.getEmail()));
	}
	
	
	@GetMapping("get-customer-details/{email}")
	public ResponseEntity<?> getCustomerDetails(@PathVariable String email){
		Optional<CustomerDetailsDto> response=customerService.getCustomerDetails(email);
		if(response.isEmpty()) {
			return ResponseEntity
					.status(404)
					.body(
						new MessageResponse("Customer not found"));
		}
		return ResponseEntity
				.status(200)
				.body(
					new ApiResponse(
							"Customer details fetched successfully",
							 response.get()));
	}
	
	
	@GetMapping("get-all-customers")
	public ResponseEntity<ApiResponse<List<CustomerAdminDto>>> getAllCustomers(){
		List<CustomerAdminDto> response=
				customerService
				.getAlCustomers();
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success",response));
	}
	
	
	@GetMapping("is-service-used/{userMail}/{serviceMail}")
	public ResponseEntity<ApiResponse<Boolean>> isServiceUsed(@PathVariable String userMail, @PathVariable String serviceMail){
		Boolean response=
				customerService
				.isServiceUsed(userMail, serviceMail);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Success", response));
	}
	
	
	@PostMapping("/review/{hospitalEmail}")
	public ResponseEntity<MessageResponse> addReview(
	        @PathVariable String hospitalEmail,
	        @RequestBody ReviewDto reviewDto) {

	    boolean response = customerService.addReview(hospitalEmail, reviewDto);

	    if (!response) {
	        return ResponseEntity
	                .status(404)
	                .body(new MessageResponse("Hospital not found or review failed"));
	    }

	    return ResponseEntity.status(200).body(new MessageResponse("Review submitted successfully"));
	}
	
	
	
	@GetMapping("/doctors/{emailId}")
	public ResponseEntity<?> getDoctors(@PathVariable String emailId) {

	    Optional<List<DoctorResponseDto>> optionalDoctors = customerService.getDoctors(emailId);
	            

	    if (optionalDoctors.isEmpty()) {
	        return ResponseEntity
	                .status(404)
	                .body(new MessageResponse("Invalid hospital id"));
	    }

	    List<DoctorResponseDto> doctors = optionalDoctors.get();

	    return ResponseEntity
	    			.status(200)
	    			.body(new ApiResponse(doctors.size()+" doctors fetched successfully", doctors));
	}
	
	
	@GetMapping("get-all-hospitals")
	public ResponseEntity<ApiResponse<List<HospitalOverviewDto>>> getAllHospitals(){
		List<HospitalOverviewDto> response=customerService.getAllHospitals();
		return ResponseEntity
				.status(200)
				.body(
				 new ApiResponse(response.size()+" hospitals fetched successfully", 
				 response)); 
	}
	
	@GetMapping("get-slot/{doctorId}/{date}")
	public ResponseEntity<ApiResponse<List<TimeSlotDto>>> getSlots(@PathVariable Long doctorId, @PathVariable String date){
		List<TimeSlotDto> response=customerService.fetchDoctorSlots(doctorId, date);
		return ResponseEntity
				.status(200)
				.body(
				 new ApiResponse(response.size()+" slots fetched successfully", response));
	}
	
	
	@PostMapping("/book-slot")
    public ResponseEntity<?> bookSlot(@RequestBody CustomerHospitalSlotRequestDto request) {
		
		Optional<HospitalSlotReceiptDto> receipt=
				customerService
				.bookSlot(request);
		
		if(receipt.isEmpty()) {
			return ResponseEntity
					.status(400)
					.body(new MessageResponse("Slot booking failed"));
		}
		
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Booking Succcessfull", receipt));
        
    }
	
	
	@GetMapping("get-emergency-slots/{address}")
	public ResponseEntity<ApiResponse<List<EmergencySlotDto>>> getEmergencySlotsByAddress(@PathVariable String address){
		List<EmergencySlotDto> response=
				customerService
				.getEmergencySlotsByAddress(address);
		return ResponseEntity
				.status(200)
				.body(
					new ApiResponse(response.size()+" emergency slots fetched successfully",
							response));
	}
	
	
	@GetMapping("get-appointments/{email}")
	public ResponseEntity<ApiResponse<HospitalAppointmentDto>> getHospitalAppointmentDetails(@PathVariable String email){
		List<HospitalAppointmentDto> response=
				customerService
				.getHospitalAppointments(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse(response.size()+" hospital appointments fetched sucessfully", response));
	}
	
	
	@GetMapping("get-all-transactions/{email}")
	public ResponseEntity<ApiResponse<CustomerTransactionDto>> getAllTransactions(@PathVariable String email){
		List<CustomerTransactionDto> response=
				customerService
				.getAllTransactions(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse(response.size()+" total transactions fetched", 
						response));
	}
	
	@PostMapping("verify-hospital-slot/{bookingId}")
	public ResponseEntity<MessageResponse> verifyHospitalSlot(@PathVariable String bookingId) {
		customerService
		.verifyHospitalSlot(bookingId);
		return ResponseEntity
		.status(200)
		.body(new MessageResponse("Process under request"));
	}
	
	@GetMapping("get-past-hospital-appointments/{email}")
	public ResponseEntity<ApiResponse<PastAppointmentDto>> getPastHospitalAppointment(@PathVariable String email){
		List<PastAppointmentDto> response=
				customerService
				.getPastHospitalAppointments(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse(response.size()+" total past appointments fetched", 
						response));
	}
	
	
	@PostMapping("/book-consultant-slot")
    public ResponseEntity<?> bookConsultantSlot(@RequestBody CustomerConsultantSlotRequestDto request) {
		
		Optional<ConsultantSlotReceiptDto> receipt=
				customerService
				.bookConsultantSlot(request);
		
		if(receipt.isEmpty()) {
			return ResponseEntity
					.status(400)
					.body(new MessageResponse("Slot booking failed"));
		}
		
		return ResponseEntity
				.status(200)
				.body(new ApiResponse("Booking Succcessfull", receipt));
        
    }
	
	
	@GetMapping("get-consultant-appointments/{email}")
	public ResponseEntity<ApiResponse<ConsultantAppointmentResponseDto>> getConsultantAppointmentDetails(@PathVariable String email){
		List<ConsultantAppointmentResponseDto> response=
				customerService
				.getConsultantAppointmentsByCustomerEmail(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse(response.size()+" consultant appointments fetched sucessfully", response));
	}
	
	
	
	@PostMapping("verify-consultant-slot/{bookingId}")
	public ResponseEntity<MessageResponse> verifyConsultantSlot(@PathVariable String bookingId) {
		customerService
		.verifyConsultantSlot(bookingId);
		return ResponseEntity
		.status(200)
		.body(new MessageResponse("Process under request"));
	}
	
	
	@GetMapping("get-past-consultant-appointments/{email}")
	public ResponseEntity<ApiResponse<PastAppointmentDto>> getPastConsultantAppointment(@PathVariable String email){
		List<ConsultantPastAppointmentResponseDto> response=
				customerService
				.getPastConsultantAppointments(email);
		return ResponseEntity
				.status(200)
				.body(new ApiResponse(response.size()+" total past appointments fetched", 
						response));
	}
	

}

package com.schedulink.consultant.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedulink.consultant.dto.ApiResponse;
import com.schedulink.consultant.dto.BookSlotRequest;
import com.schedulink.consultant.dto.ConsultantBookedSlotDto;
import com.schedulink.consultant.dto.ConsultantDto;
import com.schedulink.consultant.dto.CreateTimeSlotsRequest;
import com.schedulink.consultant.dto.LoginDto;
import com.schedulink.consultant.dto.MessageResponse;
import com.schedulink.consultant.dto.ReviewDto;
import com.schedulink.consultant.dto.ReviewResponseDto;
import com.schedulink.consultant.dto.TimeSlotDto;
import com.schedulink.consultant.dto.TimeSlotResponseDto;
import com.schedulink.consultant.entity.Schedule;
import com.schedulink.consultant.service.ConsultantService;

@RestController
@RequestMapping("schedulink/api/consultant/service")
public class ConsultantController {
	
		@Autowired
		private ConsultantService consultantService;
		
		
		@PostMapping("login")
		public ResponseEntity<ApiResponse<String>> loginAuth(@RequestBody LoginDto loginDto){
			String response=
					consultantService
					.loginAuth(loginDto.getConsultantId(), loginDto.getPassword());
			return ResponseEntity
					.status(200)
					.body(new ApiResponse("Success", response));
		}
		
		@GetMapping("get-details/{email}")
		public ResponseEntity<ApiResponse<String>> getConsultantDetails(@PathVariable String email){
			String response=
					consultantService
					.getConsultantDetails(email);
			return ResponseEntity
					.status(200)
					.body(new ApiResponse("Success", response));
		}
		
		
		@PostMapping("review/{consultantEmail}")
	    public ResponseEntity<MessageResponse> addReview(
	            @PathVariable String consultantEmail,
	            @RequestBody ReviewDto reviewDto) {

	        
	        
	        boolean response=consultantService.addReview(consultantEmail, reviewDto);
	        
	        if(!response) {
	        	return ResponseEntity.status(404).body(new MessageResponse("Review submission failed"));
	        }
	        
	        return ResponseEntity.status(200).body(new MessageResponse("Review submitted successfully"));
	    }
		
		
		@PostMapping("create-schedule/{email}/{date}")
	    public ResponseEntity<MessageResponse> createSchedule(
	            @PathVariable String email,
	            @PathVariable
	            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

			Schedule schedule = consultantService.createSchedule(email, date);

            return ResponseEntity
            		.status(200)
            		.body(new MessageResponse("Schedule created successfully"));
	    }
		
		
		@GetMapping("/get-slots/{email}/{date}")
	    public ResponseEntity<?> getSlots(
	            @PathVariable String email,
	            @PathVariable
	            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

			List<TimeSlotDto> slots = consultantService.getSlotsByEmailAndDate(email, date);
            return ResponseEntity
            		.status(200)
            		.body(new ApiResponse(slots.size()+" slots are found", slots));
	    }
		
		
		@PostMapping("create-slots")
		public ResponseEntity<?> createTimeSlots(
		        @RequestBody CreateTimeSlotsRequest request) {

			List<TimeSlotDto> slots = 
	        		consultantService
	        		.createTimeSlots(
	        				request.getEmail(),
	                        request.getDate(),
	                        request.getStartTime(),
	                        request.getEndTime(),
	                        request.getBreakMinutes(),
	                        request.getNumberOfSlots(),
	                        request.getPrice()
	        );

	        return ResponseEntity
	        		.status(200)
	        		.body(new ApiResponse("Success", slots));

		}
		
		
		@PostMapping("/slot/book")
		public ResponseEntity<ApiResponse<ConsultantBookedSlotDto>> bookSlot(@RequestBody BookSlotRequest request) {

			ConsultantBookedSlotDto bookedSlot = consultantService.bookSlot(
	                request.getSlotId(),
	                request.getUserName(),
	                request.getUserEmail()
	        );

	        return ResponseEntity.ok(new ApiResponse("Success", bookedSlot));
		}
		
		@GetMapping("/get-all-consultants")
	    public ResponseEntity<ApiResponse<?>> getAllConsultants() {

	        List<ConsultantDto> consultants = consultantService.getAllConsultants();

	        return ResponseEntity.ok(new ApiResponse(consultants.size()+" consultants found", consultants));
	    }
		
		
		@GetMapping("get-slot-price/{slotId}")
		public ResponseEntity<ApiResponse<Double>> getSlotPrice(@PathVariable Long slotId){
			Double price=
					consultantService
					.getSlotPrice(slotId);
			return ResponseEntity
					.status(200)
					.body(new ApiResponse("Sucesss", price));
		}
		
		@GetMapping("/today-booked-slots/{email}")
		public ResponseEntity<ApiResponse<List<TimeSlotResponseDto>>> getTodayBookedSlots(
		        @PathVariable String email) {

		    List<TimeSlotResponseDto> slots =
		            consultantService.getTodayBookedSlots(email);

		    return ResponseEntity.ok(new ApiResponse("Success", slots));
		}
		
		
		
		@GetMapping("/today-total-booked-slots/{email}")
		public ResponseEntity<ApiResponse<List<TimeSlotResponseDto>>> getTodayTotalBookedSlots(
		        @PathVariable String email) {

		    List<TimeSlotResponseDto> slots =
		            consultantService.getTodayTotalBookedSlots(email);

		    return ResponseEntity.ok(new ApiResponse("Success", slots));
		}
		
		
		@PostMapping("verify-slot/{bookingId}/{otp}")
		public ResponseEntity<MessageResponse> verifySlot(@PathVariable String bookingId, @PathVariable String otp){
			consultantService
			.verifyConsultantSlot(bookingId, otp);
			return ResponseEntity
					.status(200)
					.body(new MessageResponse("Slot verified"));
		}
		
		
		@GetMapping("get-all-reviews/{email}")
		public ResponseEntity<?> getAllreviews(@PathVariable String email){
			Optional<List<ReviewResponseDto>> response=
					consultantService
					.getAllReviews(email);
			if(response.isEmpty()) {
				return ResponseEntity
						.status(400)
						.body(new MessageResponse("Invalid Consultant id"));
			}
			return ResponseEntity
					.status(200)
					.body(new ApiResponse(response.get().size()+" reviews fetched successfully",
							response.get()));
			
		}
		
		
}

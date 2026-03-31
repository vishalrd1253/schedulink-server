package com.schedulink.customer.service;

import java.util.List;
import java.util.Optional;

import com.schedulink.customer.dto.ConsultantAppointmentResponseDto;
import com.schedulink.customer.dto.ConsultantPastAppointmentResponseDto;
import com.schedulink.customer.dto.ConsultantSlotReceiptDto;
import com.schedulink.customer.dto.CustomerAdminDto;
import com.schedulink.customer.dto.CustomerConsultantSlotRequestDto;
import com.schedulink.customer.dto.CustomerDetailsDto;
import com.schedulink.customer.dto.CustomerHospitalSlotRequestDto;
import com.schedulink.customer.dto.CustomerTransactionDto;
import com.schedulink.customer.dto.DoctorResponseDto;
import com.schedulink.customer.dto.EmergencySlotDto;
import com.schedulink.customer.dto.HospitalAppointmentDto;
import com.schedulink.customer.dto.HospitalOverviewDto;
import com.schedulink.customer.dto.HospitalSlotReceiptDto;
import com.schedulink.customer.dto.PastAppointmentDto;
import com.schedulink.customer.dto.ReviewDto;
import com.schedulink.customer.dto.TimeSlotDto;

public interface CustomerService {
	boolean addReview(String hospitalEmail, ReviewDto reviewDto);
	Optional<List<DoctorResponseDto>> getDoctors(String emailId);
	List<HospitalOverviewDto> getAllHospitals();
	List<TimeSlotDto> fetchDoctorSlots(Long doctorId, String date);
	Optional<HospitalSlotReceiptDto> bookSlot(CustomerHospitalSlotRequestDto request);
	boolean loginAuth(String email, String password);
	Optional<CustomerDetailsDto> getCustomerDetails(String email);
	List<EmergencySlotDto> getEmergencySlotsByAddress(String address);
	List<HospitalAppointmentDto> getHospitalAppointments(String email);
	List<CustomerTransactionDto> getAllTransactions(String email);
	void verifyHospitalSlot(String hospitalBookingId);
	List<PastAppointmentDto> getPastHospitalAppointments(String email);
	Optional<ConsultantSlotReceiptDto> bookConsultantSlot(CustomerConsultantSlotRequestDto request);
	List<ConsultantAppointmentResponseDto> getConsultantAppointmentsByCustomerEmail(String email);
	void verifyConsultantSlot(String consultantBookingId);
	List<ConsultantPastAppointmentResponseDto> getPastConsultantAppointments(String email);
	List<CustomerAdminDto> getAlCustomers();
	boolean isServiceUsed(String userMail, String serviceMail);
}

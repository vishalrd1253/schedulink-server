package com.schedulink.customer.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.customer.client.ConsultantClient;
import com.schedulink.customer.client.HospitalFeignClient;
import com.schedulink.customer.client.SystemClient;
import com.schedulink.customer.dao.CustomerDao;
import com.schedulink.customer.dto.ApiResponse;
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
import com.schedulink.customer.entity.ConsultantAppointment;
import com.schedulink.customer.entity.ConsultantPastAppointment;
import com.schedulink.customer.entity.CustomerEntity;
import com.schedulink.customer.entity.CustomerTransaction;
import com.schedulink.customer.entity.HospitalAppointment;
import com.schedulink.customer.entity.PastAppointment;
import com.schedulink.customer.entity.WalletEntity;
import com.schedulink.customer.util.PasswordUtil;

import feign.FeignException;

@Service
public class CustomerServiceImpl implements CustomerService{
	
		@Autowired
		private HospitalFeignClient hospitalFeignClient;
		
		@Autowired
		private SystemClient systemClient;
		
		@Autowired
		private ConsultantClient consultantClient;
		
		@Autowired
		private CustomerDao customerDao;
		
		@Autowired
		private ModelMapper mapper;
		
		
		@Override
		public boolean loginAuth(String email, String password) {
			Optional<CustomerEntity> optionalCustomer=customerDao.getCustomerById(email);
			if(optionalCustomer.isEmpty()) {
				return false;
			}
			return PasswordUtil
					.isMatches(password,
							optionalCustomer
							.get()
							.getPassword());
					
		}
		
		@Override
		public Optional<CustomerDetailsDto> getCustomerDetails(String email){
			Optional<CustomerEntity> optionalCustomer=customerDao
															.getCustomerById(email);
			if(optionalCustomer.isEmpty()) {
				return Optional.empty();
			}
			CustomerDetailsDto customerDetails=mapper
												.map(
													optionalCustomer.get(),
													CustomerDetailsDto.class);
			customerDetails
			.setWalletPoints(optionalCustomer
					.get()
					.getWallet()
					.getBalance());
			return Optional.of(customerDetails);
		}
		
		
		@Override
		public List<CustomerAdminDto> getAlCustomers(){
			return customerDao
					.getAllCustomers()
					.stream()
					.map(e->mapper.map(e, CustomerAdminDto.class))
					.toList();
		}
		
		
		@Override
		public boolean addReview(String hospitalEmail, ReviewDto reviewDto) {
	
		    try {
		        hospitalFeignClient.addReview(hospitalEmail, reviewDto);
		        return true;
	
		    } catch (FeignException.NotFound e) {
		        return false; 
		    }
		}
		
		
		@Override
		public Optional<List<DoctorResponseDto>> getDoctors(String emailId) {
	
		    try {
		        ApiResponse<List<DoctorResponseDto>> response =
		                hospitalFeignClient.getDoctors(emailId);
	
		        return Optional.of(response.getData());
	
		    } catch (FeignException.NotFound e) {
		        return Optional.empty(); 
		    }
		}
		
		
		@Override
		public List<HospitalOverviewDto> getAllHospitals(){
			return hospitalFeignClient.getAllHospitals().getData();
		}
		
		
		@Override
		public List<TimeSlotDto> fetchDoctorSlots(Long doctorId, String date) {
	        try {
	            return hospitalFeignClient.getScheduleSlots(doctorId, date).getData();
	        } catch (FeignException.NotFound e) {
	            return List.of(); 
	        } catch (FeignException e) {
	            throw e; 
	        }
	    }
		
		
		@Override
		public List<EmergencySlotDto> getEmergencySlotsByAddress(String address){
			List<EmergencySlotDto> response=
					hospitalFeignClient
					.getEmergencySlots(address)
					.getData();
			return response;
		}
		
		
		@Override
		public Optional<HospitalSlotReceiptDto> bookSlot(CustomerHospitalSlotRequestDto request) {
				Long slotId=request.getSlotId();
				Double price=0.0;
				try {
					price=hospitalFeignClient
							.getSlotPrice(slotId)
							.getData();
				} catch (FeignException e) {
					throw new RuntimeException("Invalid Slot request");
				}
				
				
				Optional<CustomerEntity> optionalCustomer=
						customerDao
						.getCustomerById(request.getUserEmail());
				if(optionalCustomer.isEmpty()) {
					throw new RuntimeException("Invalid user");
				}
				
				WalletEntity wallet=optionalCustomer
										.get()
										.getWallet();
				
				Double balance=wallet.getBalance();
				if(price>balance) {
					throw new RuntimeException("Insufficient balance");
				}
				
				wallet.setBalance(balance-price);
				wallet.setReserved(price);
				customerDao.updateWallet(wallet);
				///notification.....
				
				
				WalletEntity lockedWallet=customerDao.getWallet(request.getUserEmail()).get();
				CustomerEntity customer=optionalCustomer.get();
				try {
					HospitalSlotReceiptDto receiptDto=
							systemClient
							.bookHospitalSlot(request)
							.getData();
					lockedWallet
					.setReserved(0.0);
					//operations ........
					HospitalAppointment appointment = HospitalAppointment.builder()
					        .hospitalName(receiptDto.getHospitalName())
					        .hospitalEmail(receiptDto.getHospitalEmail())
					        .doctorName(receiptDto.getDoctorName())
					        .price(receiptDto.getPrice())
					        .customer(customer) 
					        .bookingId(receiptDto.getBookingId())
					        .date(receiptDto.getDate())
					        .hospitalAddress(receiptDto.getHospitalAddress())
					        .otp(receiptDto.getOtp())
					        .slotId(receiptDto.getSlotId())
					        .speciality(receiptDto.getSpeciality())
					        .startTime(receiptDto.getStartTime())
					        .status(receiptDto.getStatus())
					        .type(receiptDto.getType())
					        .build();
					
					CustomerTransaction transaction=
							CustomerTransaction
							.builder()
							.bookingId(receiptDto.getBookingId())
							.customer(customer)
							.price(receiptDto.getPrice())
							.remark("Appointment for medical checkup")
							.service("Hospital")
							.type("DEBITED")
							.build();
					
					customer
					.getAppointments()
					.add(appointment);
					
					customer
					.getTransactions()
					.add(transaction);
					
					customerDao
					.updateCustomer(customer);
					
					return Optional.of(receiptDto);
				} catch (FeignException e) {
					lockedWallet
					.setBalance(lockedWallet.getBalance()+lockedWallet.getReserved());
					lockedWallet
					.setReserved(0.0);
				}
				finally {
					customerDao.updateWallet(lockedWallet);
				}
				return Optional.empty();
	    }
		
		
		
		@Override
		public List<HospitalAppointmentDto> getHospitalAppointments(String email){
			Optional<CustomerEntity> optionalCustomer=
					customerDao
					.getCustomerById(email);
			if(optionalCustomer.isEmpty()) {
				throw new RuntimeException("Invalid user id");
			}
			List<HospitalAppointment> appointmentEntity=
					optionalCustomer
					.get()
					.getAppointments();
			List<HospitalAppointmentDto> response=
					appointmentEntity
					.stream()
					.map(e->mapper.map(e, HospitalAppointmentDto.class))
					.toList();
			return response;
				
		}
		
		
		@Override
		public boolean isServiceUsed(String userMail, String serviceMail) {
			Optional<CustomerEntity> optionalCustomer=
					customerDao
					.getCustomerById(userMail);
			if(optionalCustomer.isEmpty()) {
				throw new RuntimeException("Invalid user id");
			}
			
			Set<String> hs=
					optionalCustomer
					.get()
					.getSavedEmails();
			return hs.contains(serviceMail);
		}
		
		@Override
		public List<CustomerTransactionDto> getAllTransactions(String email){
			Optional<CustomerEntity> optionalCustomer=
					customerDao
					.getCustomerById(email);
			if(optionalCustomer.isEmpty()) {
				throw new RuntimeException("Invalid user id");
			}
			List<CustomerTransaction> txn=
					optionalCustomer
					.get()
					.getTransactions();
			List<CustomerTransactionDto> response=
					txn
					.stream()
					.map(e->mapper.map(e, CustomerTransactionDto.class))
					.toList();
			return response;
		}
		
		
		
		@Override
		public void verifyHospitalSlot(String hospitalBookingId) {
			Optional<HospitalAppointment> optionalAppointment=
					customerDao
					.getAppointByBookingId(hospitalBookingId);
			if(optionalAppointment.isEmpty()) {
				throw new RuntimeException("Invalid booking id");
			}
			HospitalAppointment appointment=
					optionalAppointment
					.get();
			CustomerEntity customer=
					customerDao
					.getCustomerById(appointment.getCustomer().getEmail())
					.get();
			appointment
			.setStatus("Verified");
			
			PastAppointment pastAppointment=
					mapper
					.map(appointment, PastAppointment.class);
			
			customer.getSavedEmails().add(appointment.getHospitalEmail());
			customer.getPastAppointments().add(pastAppointment);
			
			customer.getAppointments().remove(appointment);
			
			customerDao
			.updateCustomer(customer);
		}
		
		
		@Override
		public List<PastAppointmentDto> getPastHospitalAppointments(String email){
			Optional<CustomerEntity> optionalCustomer=
					customerDao
					.getCustomerById(email);
			if(optionalCustomer.isEmpty()) {
				throw new RuntimeException("Invalid customer id");
			}
			return optionalCustomer
					.get()
					.getPastAppointments()
					.stream()
					.map(pa->mapper.map(pa, PastAppointmentDto.class))
					.toList();
			
		}
		
		
		
		
		@Override
		public Optional<ConsultantSlotReceiptDto> bookConsultantSlot(CustomerConsultantSlotRequestDto request) {
			Long slotId=request.getSlotId();
			Double price=0.0;
			try {
				price=consultantClient
						.getSlotPrice(slotId)
						.getData();
			} catch (FeignException e) {
				throw new RuntimeException("Invalid Slot request");
			}
			
			
			Optional<CustomerEntity> optionalCustomer=
					customerDao
					.getCustomerById(request.getUserEmail());
			if(optionalCustomer.isEmpty()) {
				throw new RuntimeException("Invalid user");
			}
			
			WalletEntity wallet=optionalCustomer
									.get()
									.getWallet();
			
			Double balance=wallet.getBalance();
			if(price>balance) {
				throw new RuntimeException("Insufficient balance");
			}
			
			wallet.setBalance(balance-price);
			wallet.setReserved(price);
			customerDao.updateWallet(wallet);
			///notification.....
			
			
			WalletEntity lockedWallet=customerDao.getWallet(request.getUserEmail()).get();
			CustomerEntity customer=optionalCustomer.get();
			try {
				ConsultantSlotReceiptDto receiptDto=
						systemClient
						.bookConsultantSlot(request)
						.getData();
				lockedWallet
				.setReserved(0.0);
				//operations ........
				ConsultantAppointment appointment=
						ConsultantAppointment
						.builder()
						.bookingId(receiptDto.getBookingId())
						.consultantAddress(request.getConsultantAddress())
						.consultantEmail(receiptDto.getConsultantEmail())
						.consultantName(receiptDto.getConsultantName())
						.customer(customer)
						.date(receiptDto.getDate())
						.otp(receiptDto.getOtp())
						.price(receiptDto.getPrice())
						.slotId(receiptDto.getSlotId())
						.startTime(receiptDto.getStartTime())
						.status(receiptDto.getStatus())
						.type(receiptDto.getType())
						.build();
				
				CustomerTransaction transaction=
						CustomerTransaction
						.builder()
						.bookingId(receiptDto.getBookingId())
						.customer(customer)
						.price(receiptDto.getPrice())
						.remark("Appointment for Consultany ")
						.service("Consultant")
						.type("DEBITED")
						.build();
				
				customer
				.getConsultantAppointments()
				.add(appointment);
				
				customer
				.getTransactions()
				.add(transaction);
				
				customerDao
				.updateCustomer(customer);
				
				return Optional.of(receiptDto);
			} catch (FeignException e) {
				lockedWallet
				.setBalance(lockedWallet.getBalance()+lockedWallet.getReserved());
				lockedWallet
				.setReserved(0.0);
			}
			finally {
				customerDao.updateWallet(lockedWallet);
			}
			return Optional.empty();
    }
		
		
		@Override
		public List<ConsultantAppointmentResponseDto> getConsultantAppointmentsByCustomerEmail(String email) {

		    
		    CustomerEntity customer = customerDao.getCustomerById(email)
		            .orElseThrow(() -> new RuntimeException("Customer not found"));

		    
		    List<ConsultantAppointment> appointments = customer.getConsultantAppointments();

		    
		    return appointments.stream()
		            .map(app -> ConsultantAppointmentResponseDto.builder()
		                    .id(app.getId())
		                    .bookingId(app.getBookingId())
		                    .consultantName(app.getConsultantName())
		                    .consultantAddress(app.getConsultantAddress())
		                    .date(app.getDate())
		                    .startTime(app.getStartTime())
		                    .otp(app.getOtp())
		                    .type(app.getType())
		                    .build())
		            .toList();
		}
		
		
		
		
		@Override
		public void verifyConsultantSlot(String consultantBookingId) {
			Optional<ConsultantAppointment> optionalAppointment=
					customerDao
					.getConsultantAppointByBookingId(consultantBookingId);
			if(optionalAppointment.isEmpty()) {
				throw new RuntimeException("Invalid booking id");
			}
			ConsultantAppointment appointment=
					optionalAppointment
					.get();
			CustomerEntity customer=
					customerDao
					.getCustomerById(appointment.getCustomer().getEmail())
					.get();
			appointment
			.setStatus("Verified");
			
			ConsultantPastAppointment pastAppointment=
					mapper
					.map(appointment, ConsultantPastAppointment.class);
			
			customer.getSavedEmails().add(appointment.getConsultantEmail());
			customer.getConsultantPastAppointments().add(pastAppointment);
			
			customer.getConsultantAppointments().remove(appointment);
			
			customerDao
			.updateCustomer(customer);
		}
		
		
		
		@Override
		public List<ConsultantPastAppointmentResponseDto> getPastConsultantAppointments(String email){
			Optional<CustomerEntity> optionalCustomer=
					customerDao
					.getCustomerById(email);
			if(optionalCustomer.isEmpty()) {
				throw new RuntimeException("Invalid customer id");
			}
			return optionalCustomer
					.get()
					.getConsultantPastAppointments()
					.stream()
					.map(pa->mapper.map(pa, ConsultantPastAppointmentResponseDto.class))
					.toList();
			
		}
}

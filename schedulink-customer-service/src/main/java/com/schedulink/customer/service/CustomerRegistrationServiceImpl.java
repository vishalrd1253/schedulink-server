package com.schedulink.customer.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.customer.client.SystemClient;
import com.schedulink.customer.dao.CustomerDao;
import com.schedulink.customer.dao.CustomerRegistrationDao;
import com.schedulink.customer.dto.CustomerDTO;
import com.schedulink.customer.entity.CustomerEntity;
import com.schedulink.customer.entity.CustomerRegistrationSession;
import com.schedulink.customer.util.OtpUtil;
import com.schedulink.customer.util.PasswordUtil;
import com.schedulink.customer.util.SessionUtil;

@Service
public class CustomerRegistrationServiceImpl implements CustomerRegistrationService{
	
		@Autowired
		private CustomerRegistrationDao customerRegistrationDao;
		
		@Autowired
		private SystemClient systemFeignClient;
		
		
		@Autowired
		private CustomerDao customerDao;
		
		@Autowired
		private ModelMapper mapper;
		
		@Override
		public boolean isSessionValid(String sessionId) {
			return customerRegistrationDao.isSessionIdExists(sessionId);
		}
		
		
		@Override
		public String createSession(CustomerDTO customerDto) {
			boolean isEmailExists=
					customerDao
					.isCustomerIdExists(customerDto.getEmail());
			if(isEmailExists) {
				throw new RuntimeException("Email id alredy exists");
			}
			String password=PasswordUtil.encode(customerDto.getPassword());
			CustomerRegistrationSession newSession=mapper.map(customerDto, CustomerRegistrationSession.class);
			String otp=OtpUtil.generateOtp();
			String sessionId=SessionUtil.generateSessionId();
			newSession.setPassword(password);
			newSession.setSessionId(sessionId);
			newSession.setOtp(otp);
			newSession.setExpiryTime(LocalDateTime.now().plusMinutes(5));
			
			systemFeignClient
			.sendCustomerRegistrationOtp(customerDto.getEmail(), otp);
			
			
			return customerRegistrationDao.createSession(newSession).getSessionId();
		}
		
		
		@Override
		public String verifyOtp(String sessionId, String otp) {
			Optional<CustomerRegistrationSession> optionalSession=customerRegistrationDao.getSessionById(sessionId);
			
			if(optionalSession.isEmpty()) {
				throw new RuntimeException("Invalid Session");
			}
			if(!otp.equals(optionalSession.get().getOtp())  ||  LocalDateTime.now().isAfter(optionalSession.get().getExpiryTime())){
				throw new RuntimeException("Invalid Otp or expired");
			}
			
			String customerEmail=createNewCustomer(optionalSession.get());
			customerRegistrationDao.deleteSessionById(sessionId);
			
			return customerEmail;
			
		}
		
		
		
		private String createNewCustomer(CustomerRegistrationSession session) {
			
			CustomerEntity newCustomerEntity=CustomerEntity.builder()
															.email(session.getEmail())
															.password(session.getPassword())
															.fullName(session.getFullName())
															.build();
			
			CustomerEntity newCustomer=
					customerDao
					.saveCustomer(newCustomerEntity);
			String id=newCustomer
					.getEmail();
			return id;
			
		}
	
	
	
}

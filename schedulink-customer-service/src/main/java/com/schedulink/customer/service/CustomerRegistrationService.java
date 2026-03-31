package com.schedulink.customer.service;

import com.schedulink.customer.dto.CustomerDTO;

public interface CustomerRegistrationService {
	boolean isSessionValid(String sessionId);
	String createSession(CustomerDTO customerDto);
	String verifyOtp(String sessionId, String otp);
	
}

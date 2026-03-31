package com.schedulink.customer.dao;

import java.util.Optional;

import com.schedulink.customer.entity.CustomerRegistrationSession;

public interface CustomerRegistrationDao {
	boolean isSessionIdExists(String sessionId);
	CustomerRegistrationSession createSession(CustomerRegistrationSession session);
	CustomerRegistrationSession updateCustomerSession(CustomerRegistrationSession customerSession);
	Optional<CustomerRegistrationSession> getSessionById(String sessionId);
	void deleteSessionById(String sessionId);
}

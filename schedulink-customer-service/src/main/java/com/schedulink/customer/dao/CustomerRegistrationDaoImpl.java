package com.schedulink.customer.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.customer.entity.CustomerRegistrationSession;
import com.schedulink.customer.repository.CustomerRegistrationSessionRepository;

@Repository
public class CustomerRegistrationDaoImpl implements CustomerRegistrationDao{
	
	@Autowired
	private CustomerRegistrationSessionRepository customerRegistrationSessionRepository;
	
	
	@Override
	public boolean isSessionIdExists(String sessionId) {
		return customerRegistrationSessionRepository.existsById(sessionId);
	}
	
	@Override
	public CustomerRegistrationSession createSession(CustomerRegistrationSession session) {
		return customerRegistrationSessionRepository.save(session);
	}
	
	@Override
	public CustomerRegistrationSession updateCustomerSession(CustomerRegistrationSession customerSession) {
		return customerRegistrationSessionRepository.save(customerSession);
	}
	
	@Override
	public Optional<CustomerRegistrationSession> getSessionById(String sessionId){
		return customerRegistrationSessionRepository.findById(sessionId);
	}
	
	@Override
	public void deleteSessionById(String sessionId) {
		customerRegistrationSessionRepository.deleteById(sessionId);
	}
	

}

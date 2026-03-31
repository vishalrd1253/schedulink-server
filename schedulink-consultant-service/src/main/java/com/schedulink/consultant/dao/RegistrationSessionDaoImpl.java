package com.schedulink.consultant.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.consultant.entity.RegistrationSession;
import com.schedulink.consultant.repository.RegistrationSessionRepository;

@Repository
public class RegistrationSessionDaoImpl implements RegistrationSessionDao{
	
	@Autowired
	private RegistrationSessionRepository registrationSessionRepository;
	
	@Override
	public boolean isSessionValid(String sessionId) {
		return registrationSessionRepository.existsById(sessionId);
	}
	
	
	@Override
	public RegistrationSession createSession(RegistrationSession session) {
		return registrationSessionRepository.save(session);
	}
	
	
	@Override
	public Optional<RegistrationSession> getSessionById(String sessionId){
		return registrationSessionRepository.findById(sessionId);
	}
	
	
	@Override
	public RegistrationSession updateSession(RegistrationSession session) {
		return registrationSessionRepository.save(session);
	}
	
	
	@Override
	public void deleteSessionById(String sessionId) {
		registrationSessionRepository.deleteById(sessionId);
	}
}

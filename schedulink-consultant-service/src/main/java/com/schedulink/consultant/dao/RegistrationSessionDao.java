package com.schedulink.consultant.dao;

import java.util.Optional;

import com.schedulink.consultant.entity.RegistrationSession;

public interface RegistrationSessionDao {
	RegistrationSession createSession(RegistrationSession session);
	Optional<RegistrationSession> getSessionById(String sessionId);
	RegistrationSession updateSession(RegistrationSession session);
	void deleteSessionById(String sessionId);
	boolean isSessionValid(String sessionId);
}

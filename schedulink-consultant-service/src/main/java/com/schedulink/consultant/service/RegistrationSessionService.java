package com.schedulink.consultant.service;

import java.util.Optional;

import com.schedulink.consultant.dto.ConsultantInfo;

public interface RegistrationSessionService {
	Optional<String> createSession(String email);
	boolean verifyOtp(String sessionId, String otp);
	Optional<String> saveRequest(String sessionId, ConsultantInfo info);
}

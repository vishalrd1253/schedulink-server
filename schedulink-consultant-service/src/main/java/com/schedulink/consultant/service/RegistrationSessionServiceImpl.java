package com.schedulink.consultant.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.consultant.client.SystemFeignClient;
import com.schedulink.consultant.dao.ConsultantDao;
import com.schedulink.consultant.dao.ConsultantRequestDao;
import com.schedulink.consultant.dao.RegistrationSessionDao;
import com.schedulink.consultant.dto.ConsultantInfo;
import com.schedulink.consultant.entity.ConsultantRequest;
import com.schedulink.consultant.entity.RegistrationSession;
import com.schedulink.consultant.util.OtpUtil;
import com.schedulink.consultant.util.SessionUtil;


@Service
public class RegistrationSessionServiceImpl implements RegistrationSessionService{
	
		@Autowired
		private RegistrationSessionDao registrationSessionDao;
		
		@Autowired
		private ConsultantDao consultantDao;
		
		@Autowired
		private ConsultantRequestDao consultantRequestDao;
		
		
		@Autowired
		private SystemFeignClient systemFeignClient;
		
		
		@Override
		public Optional<String> createSession(String email) {
			boolean isEmailExists=consultantDao.isIdExists(email);
			if(isEmailExists) {
				return Optional.empty();
			}
			String newSessionId=SessionUtil.generateSessionId();
			String otp=OtpUtil.generateOtp();
			
			systemFeignClient
			.sendConsultantOtp(email, otp);
			
			
			RegistrationSession newSession=RegistrationSession
												.builder()
												.sessionId(newSessionId)
												.email(email)
												.otp(otp)
												.expiryDeadline(LocalDateTime.now().plusMinutes(5))
												.build();
			return Optional.of(registrationSessionDao.createSession(newSession)
					.getSessionId());
		}
		
		
		@Override
		public boolean verifyOtp(String sessionId, String otp) {
			Optional<RegistrationSession> optionalSession=
					registrationSessionDao
					.getSessionById(sessionId);
			if(optionalSession.isEmpty()) {
				return false;
			}
			if(!otp.equalsIgnoreCase(optionalSession.get().getOtp()) || LocalDateTime.now().isAfter(optionalSession.get().getExpiryDeadline())) {
				return false;
			}
			return true;
		}
		
		
		@Override
		public Optional<String> saveRequest(String sessionId, ConsultantInfo info) {
			Optional<RegistrationSession> optionalSession=
					registrationSessionDao
					.getSessionById(sessionId);
			if(optionalSession.isEmpty()) {
				return Optional.empty();
			}
			ConsultantRequest request=
					ConsultantRequest
					.builder()
					.email(optionalSession.get().getEmail())
					.name(info.getName())
					.address(info.getAddress())
					.pincode(info.getPincode())
					.specialization(info.getSpecialization())
					.qualifications(new ArrayList<>(info.getQualifications()))
					.build();
			String requestId=consultantRequestDao
								.saveRequest(request)
								.getRequestId();
			registrationSessionDao.deleteSessionById(sessionId);
			//email here in future..
			return Optional.of(requestId);
			
		}

}

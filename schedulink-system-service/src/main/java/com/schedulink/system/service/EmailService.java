package com.schedulink.system.service;

public interface EmailService {
	void sendRegistrationOtpEmail(String toEmail, String otp);
	void sendHospitalRegistrationOtpEmail(String toEmail, String otp);
	void sendConsultantRegistrationOtpEmail(String toEmail, String otp);
	void sendHospitalApprovalMail(String toEmail, String username, String password);
	void sendConsultantApprovalMail(String toEmail, String username, String password);
}

package com.schedulink.system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;


@Service
public class EmailServiceImpl implements EmailService{
		
	@Autowired
	private JavaMailSender mailSender;
	
	
	
	@Override
	@Async
	public void sendRegistrationOtpEmail(String toEmail, String otp) {
    try {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setTo(toEmail);
        helper.setSubject("Schedulink - Verify Your Account (OTP)");

        String htmlTemplate = """
            <!DOCTYPE html>
            <html>
            <head>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        background-color: #f4f7ff;
                        margin: 0;
                        padding: 0;
                    }
                    .container {
                        max-width: 500px;
                        margin: 30px auto;
                        background: #ffffff;
                        border-radius: 12px;
                        box-shadow: 0 10px 25px rgba(0,0,0,0.08);
                        overflow: hidden;
                    }
                    .header {
                        background: linear-gradient(135deg, #2563eb, #1e40af);
                        padding: 20px;
                        color: white;
                        font-size: 22px;
                        font-weight: bold;
                    }
                    .content {
                        padding: 25px;
                        color: #333;
                    }
                    .otp-box {
                        text-align: center;
                        margin: 20px 0;
                    }
                    .otp {
                        display: inline-block;
                        font-size: 28px;
                        letter-spacing: 6px;
                        font-weight: bold;
                        color: #2563eb;
                        background: #eef4ff;
                        padding: 12px 20px;
                        border-radius: 8px;
                    }
                    .footer {
                        font-size: 12px;
                        color: #777;
                        text-align: center;
                        padding: 15px;
                        background: #f9fafb;
                    }
                </style>
            </head>
            <body>

                <div class="container">
                    <div class="header">Schedulink</div>

                    <div class="content">
                        <h2>Verify Your Account</h2>
                        <p>Hello,</p>

                        <p>Thank you for registering with <b>Schedulink</b>.</p>

                        <div class="otp-box">
                            <div class="otp">%s</div>
                        </div>

                        <p>This OTP is valid for <b>5 minutes</b>. Do not share it.</p>

                        <p>Regards,<br><b>Schedulink Team</b></p>
                    </div>

                    <div class="footer">
                        © 2026 Schedulink
                    </div>
                </div>

            </body>
            </html>
            """;

        String htmlContent = htmlTemplate.formatted(otp); // ✅ inject OTP

        helper.setText(htmlContent, true);
        mailSender.send(message);

    } catch (Exception e) {
        throw new RuntimeException("Failed to send OTP email", e);
    }
}
	
	
	
	
	@Override
	@Async
	public void sendHospitalRegistrationOtpEmail(String toEmail, String otp) {
	    try {
	        MimeMessage message = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

	        helper.setTo(toEmail);
	        helper.setSubject("Schedulink - Hospital Verification OTP");

	        String htmlTemplate = """
	            <!DOCTYPE html>
	            <html>
	            <head>
	                <style>
	                    body {
	                        font-family: Arial, sans-serif;
	                        background-color: #f0fdfc;
	                        margin: 0;
	                        padding: 0;
	                    }
	                    .container {
	                        max-width: 520px;
	                        margin: 30px auto;
	                        background: #ffffff;
	                        border-radius: 12px;
	                        box-shadow: 0 10px 25px rgba(0,0,0,0.08);
	                        overflow: hidden;
	                    }
	                    .header {
	                        background: linear-gradient(135deg, #0f766e, #115e59);
	                        padding: 20px;
	                        color: white;
	                        font-size: 22px;
	                        font-weight: bold;
	                    }
	                    .content {
	                        padding: 25px;
	                        color: #333;
	                    }
	                    .otp-box {
	                        text-align: center;
	                        margin: 25px 0;
	                    }
	                    .otp {
	                        display: inline-block;
	                        font-size: 30px;
	                        letter-spacing: 8px;
	                        font-weight: bold;
	                        color: #0f766e;
	                        background: #ecfeff;
	                        padding: 14px 22px;
	                        border-radius: 10px;
	                        border: 1px dashed #0f766e;
	                    }
	                    .info-box {
	                        background: #f0fdfa;
	                        border-left: 4px solid #0f766e;
	                        padding: 10px;
	                        margin-top: 15px;
	                        font-size: 14px;
	                    }
	                    .footer {
	                        font-size: 12px;
	                        color: #777;
	                        text-align: center;
	                        padding: 15px;
	                        background: #f9fafb;
	                    }
	                </style>
	            </head>
	            <body>

	                <div class="container">
	                    <div class="header">Schedulink Healthcare Network</div>

	                    <div class="content">
	                        <h2>Hospital Registration Verification</h2>

	                        <p>Dear Healthcare Provider,</p>

	                        <p>
	                            Thank you for registering your hospital with 
	                            <b>Schedulink</b>. Please use the OTP below to verify 
	                            your hospital account and activate your services.
	                        </p>

	                        <div class="otp-box">
	                            <div class="otp">%s</div>
	                        </div>

	                        <div class="info-box">
	                            ⚕ This OTP is valid for <b>5 minutes</b>.<br>
	                            ⚕ Please do not share it with anyone for security reasons.
	                        </div>

	                        <p>
	                            Once verified, you will be able to manage appointments, 
	                            doctors, and patient interactions seamlessly.
	                        </p>

	                        <p>Regards,<br><b>Schedulink Medical Team</b></p>
	                    </div>

	                    <div class="footer">
	                        © 2026 Schedulink | Secure Healthcare Platform
	                    </div>
	                </div>

	            </body>
	            </html>
	            """;

	        String htmlContent = htmlTemplate.formatted(otp);

	        helper.setText(htmlContent, true);
	        mailSender.send(message);

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to send hospital OTP email", e);
	    }
	}
	
	
	@Override
	@Async
	public void sendConsultantRegistrationOtpEmail(String toEmail, String otp) {
	    try {
	        MimeMessage message = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

	        helper.setTo(toEmail);
	        helper.setSubject("Schedulink - Consultant Account Verification");

	        String htmlTemplate = """
	            <!DOCTYPE html>
	            <html>
	            <head>
	                <style>
	                    body {
	                        font-family: 'Segoe UI', Arial, sans-serif;
	                        background-color: #f9fafb;
	                        margin: 0;
	                        padding: 0;
	                    }
	                    .container {
	                        max-width: 520px;
	                        margin: 30px auto;
	                        background: #ffffff;
	                        border-radius: 12px;
	                        box-shadow: 0 8px 20px rgba(0,0,0,0.06);
	                        overflow: hidden;
	                    }
	                    .header {
	                        background: linear-gradient(135deg, #4f46e5, #3730a3);
	                        padding: 20px;
	                        color: white;
	                        font-size: 22px;
	                        font-weight: bold;
	                    }
	                    .content {
	                        padding: 25px;
	                        color: #333;
	                    }
	                    .otp-box {
	                        text-align: center;
	                        margin: 25px 0;
	                    }
	                    .otp {
	                        display: inline-block;
	                        font-size: 30px;
	                        letter-spacing: 8px;
	                        font-weight: bold;
	                        color: #4f46e5;
	                        background: #eef2ff;
	                        padding: 14px 24px;
	                        border-radius: 10px;
	                    }
	                    .info-box {
	                        background: #f1f5f9;
	                        padding: 12px;
	                        border-left: 4px solid #4f46e5;
	                        font-size: 14px;
	                        margin-top: 15px;
	                    }
	                    .footer {
	                        font-size: 12px;
	                        color: #777;
	                        text-align: center;
	                        padding: 15px;
	                        background: #f9fafb;
	                    }
	                </style>
	            </head>
	            <body>

	                <div class="container">
	                    <div class="header">Schedulink Consultant Portal</div>

	                    <div class="content">
	                        <h2>Verify Your Consultant Account</h2>

	                        <p>Dear Consultant,</p>

	                        <p>
	                            Welcome to <b>Schedulink</b>. We are excited to have you onboard as a professional consultant.
	                        </p>

	                        <p>
	                            Please use the following One-Time Password (OTP) to verify your account and start offering your services on our platform.
	                        </p>

	                        <div class="otp-box">
	                            <div class="otp">%s</div>
	                        </div>

	                        <div class="info-box">
	                            🔒 This OTP is valid for <b>5 minutes</b>.<br>
	                            🔒 Do not share this code with anyone.
	                        </div>

	                        <p>
	                            Once verified, you can manage your consultations, schedules, and connect with clients seamlessly.
	                        </p>

	                        <p>Best regards,<br><b>Schedulink Team</b></p>
	                    </div>

	                    <div class="footer">
	                        © 2026 Schedulink | Professional Services Platform
	                    </div>
	                </div>

	            </body>
	            </html>
	            """;

	        String htmlContent = htmlTemplate.formatted(otp);

	        helper.setText(htmlContent, true);
	        mailSender.send(message);

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to send consultant OTP email", e);
	    }
	}
	
	
	
	@Override
	@Async
	public void sendHospitalApprovalMail(String toEmail, String username, String password) {

	    try {
	        MimeMessage message = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(message, true);

	        helper.setTo(toEmail);
	        helper.setSubject("Schedulink Hospital Account Approved ✅");

	        String content = """
	                <html>
	                <body style="font-family: Arial, sans-serif;">
	                    
	                    <h2 style="color: green;">🎉 Congratulations!</h2>
	                    
	                    <p>Your hospital registration request has been <b>approved</b>.</p>
	                    
	                    <h3>🔐 Login Credentials:</h3>
	                    <p><b>Username:</b> %s</p>
	                    <p><b>Password:</b> %s</p>
	                    
	                    <br/>
	                    
	                    <p>Please login and change your password immediately for security purposes.</p>
	                    
	                    <br/>
	                    
	                    <p>Regards,<br/>
	                    <b>Schedulink Team</b></p>
	                    
	                </body>
	                </html>
	                """.formatted(username, password);

	        helper.setText(content, true);

	        mailSender.send(message);

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to send approval email: " + e.getMessage());
	    }
	}
	
	
	@Override
	@Async
	public void sendConsultantApprovalMail(String toEmail, String username, String password) {

	    try {
	        MimeMessage message = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(message, true);

	        helper.setTo(toEmail);
	        helper.setSubject("Schedulink Consultant Account Approved ✅");

	        String content = """
	                <html>
	                <body style="font-family: Arial, sans-serif;">
	                    
	                    <h2 style="color: green;">🎉 Congratulations!</h2>
	                    
	                    <p>Your consultant registration request has been <b>approved</b>.</p>
	                    
	                    <h3>🔐 Login Credentials:</h3>
	                    <p><b>Username:</b> %s</p>
	                    <p><b>Password:</b> %s</p>
	                    
	                    <br/>
	                    
	                    <p>You can now log in to your account and start managing your schedule.</p>
	                    
	                    <p style="color:red;"><b>⚠ Please change your password after first login.</b></p>
	                    
	                    <br/>
	                    
	                    <p>Regards,<br/>
	                    <b>Schedulink Team</b></p>
	                    
	                </body>
	                </html>
	                """.formatted(username, password);

	        helper.setText(content, true);

	        // Optional but recommended
	        helper.setFrom("no-reply@schedulink.com");

	        mailSender.send(message);

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to send consultant approval email: " + e.getMessage());
	    }
	}
}

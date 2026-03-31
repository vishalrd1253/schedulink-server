package com.schedulink.consultant.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class PasswordUtil {
	
	
	private static final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
	
	public static String encode(String password) {
		return encoder.encode(password);
	}
	
	public static boolean isMatches(String rawPassword, String hashedPassword) {
		return encoder.matches(rawPassword, hashedPassword);
	}
	
}

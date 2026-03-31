package com.schedulink.system.service;

public interface AdminService {

	String loginAuth(String username, String password, String transactionPassword, String ip);

}
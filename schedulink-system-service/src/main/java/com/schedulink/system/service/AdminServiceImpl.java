package com.schedulink.system.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.schedulink.system.dao.AdminDao;
import com.schedulink.system.entity.Admin;
import com.schedulink.system.util.PasswordUtil;


@Service
public class AdminServiceImpl implements AdminService {
	
	
	@Autowired
	private AdminDao adminDao;
	
	@Override
	public String loginAuth(String username, String password, String transactionPassword, String ip) {
		Optional<Admin> optionalAdmin=
				adminDao
				.getAdmin(username);
		if(optionalAdmin.isEmpty()) {
			throw new RuntimeException("Invalid Credentials");
		}
		if(!PasswordUtil.isMatches(password, optionalAdmin.get().getPassword()) || !PasswordUtil.isMatches(transactionPassword, optionalAdmin.get().getTransactionPassword())) {
			throw new RuntimeException("Invalid Credentials");
		}
		Admin admin=optionalAdmin
				.get();
		admin
		.getAllowedIps()
		.add(ip);
		adminDao
		.updateAdmin(admin);
		return "Schedulink Master";
		
	}
	
	
}

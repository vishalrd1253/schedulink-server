package com.schedulink.system.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.system.entity.Admin;
import com.schedulink.system.repository.AdminRepository;

@Repository
public class AdminDaoImpl implements AdminDao{
	
	@Autowired
	private AdminRepository adminRepository;
	
	
	@Override
	public Admin updateAdmin(Admin admin) {
		return adminRepository
				.save(admin);
	}
	
	@Override
	public Optional<Admin> getAdmin(String id){
		return adminRepository
				.findById(id);
	}

}

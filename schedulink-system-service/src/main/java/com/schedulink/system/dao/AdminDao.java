package com.schedulink.system.dao;

import java.util.Optional;

import com.schedulink.system.entity.Admin;

public interface AdminDao {
	Admin updateAdmin(Admin admin);
	Optional<Admin> getAdmin(String id);
}

package com.schedulink.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.system.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, String>{

}

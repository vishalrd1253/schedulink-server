package com.schedulink.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.system.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, String>{

}

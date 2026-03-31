package com.schedulink.consultant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.consultant.entity.ConsultantRequest;

public interface ConsultantRequestRepository extends JpaRepository<ConsultantRequest, String>{
	List<ConsultantRequest> findByStatus(String status);
}

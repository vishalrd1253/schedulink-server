package com.schedulink.consultant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.consultant.entity.Consultant;

public interface ConsultantRepository extends JpaRepository<Consultant, String>{
	Optional<Consultant> findByConsultantId(String consultantId);
}

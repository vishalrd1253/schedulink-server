package com.schedulink.consultant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.consultant.entity.RegistrationSession;

public interface RegistrationSessionRepository extends JpaRepository<RegistrationSession, String>{

}

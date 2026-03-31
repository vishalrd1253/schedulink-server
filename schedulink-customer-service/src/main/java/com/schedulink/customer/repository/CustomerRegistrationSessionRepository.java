package com.schedulink.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.customer.entity.CustomerRegistrationSession;

public interface CustomerRegistrationSessionRepository extends JpaRepository<CustomerRegistrationSession, String>{

}

package com.schedulink.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.customer.entity.CustomerEntity;

public interface CustomerRepository extends JpaRepository<CustomerEntity, String>{

}

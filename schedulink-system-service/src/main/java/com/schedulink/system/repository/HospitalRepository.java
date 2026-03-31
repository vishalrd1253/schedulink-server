package com.schedulink.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.system.entity.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, String>{

}

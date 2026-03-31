package com.schedulink.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.system.entity.Consultant;

public interface ConsultantRepository extends JpaRepository<Consultant, String>{

}

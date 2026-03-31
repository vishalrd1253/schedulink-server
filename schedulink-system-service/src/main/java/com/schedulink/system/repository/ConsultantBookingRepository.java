package com.schedulink.system.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.system.entity.ConsultantBooking;
import com.schedulink.system.entity.HospitalBooking;

public interface ConsultantBookingRepository extends JpaRepository<ConsultantBooking, String>{
	Optional<ConsultantBooking> findByBookingId(String bookingId);
}

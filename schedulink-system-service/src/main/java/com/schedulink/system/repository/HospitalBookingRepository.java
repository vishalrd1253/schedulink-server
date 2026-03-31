package com.schedulink.system.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.system.entity.HospitalBooking;

public interface HospitalBookingRepository extends JpaRepository<HospitalBooking, String>{
		Optional<HospitalBooking> findByBookingId(String bookingId);
}

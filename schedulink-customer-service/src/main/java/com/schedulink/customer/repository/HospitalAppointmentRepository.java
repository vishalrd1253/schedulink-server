package com.schedulink.customer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.customer.entity.HospitalAppointment;

public interface HospitalAppointmentRepository extends JpaRepository<HospitalAppointment, String>{
	Optional<HospitalAppointment> findByBookingId(String bookingId);
}

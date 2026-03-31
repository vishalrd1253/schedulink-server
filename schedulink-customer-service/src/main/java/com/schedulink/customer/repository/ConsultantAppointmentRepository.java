package com.schedulink.customer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.customer.entity.ConsultantAppointment;
import com.schedulink.customer.entity.HospitalAppointment;

public interface ConsultantAppointmentRepository extends JpaRepository<ConsultantAppointment, String>{
	Optional<ConsultantAppointment> findByBookingId(String bookingId);
}

package com.schedulink.consultant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.consultant.entity.TimeSlot;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long>{
	Optional<TimeSlot> findByBookingId(String bookingId);
}

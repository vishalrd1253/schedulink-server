package com.schedulink.system.dao;

import java.util.List;
import java.util.Optional;

import com.schedulink.system.entity.ConsultantBooking;
import com.schedulink.system.entity.HospitalBooking;

public interface ConsultantBookingDao {
	ConsultantBooking saveTxn(ConsultantBooking booking);
	Optional<ConsultantBooking> getConsultantBookingByBookingId(String bookingId);
	ConsultantBooking updateTxn(ConsultantBooking booking);
	List<ConsultantBooking> getAllBookings();
}

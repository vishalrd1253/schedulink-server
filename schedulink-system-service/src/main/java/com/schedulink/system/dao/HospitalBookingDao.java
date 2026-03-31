package com.schedulink.system.dao;

import java.util.List;
import java.util.Optional;

import com.schedulink.system.entity.HospitalBooking;

public interface HospitalBookingDao {
	HospitalBooking saveTxn(HospitalBooking booking);
	Optional<HospitalBooking> getHospitalBookingByBookingId(String bookingId);
	HospitalBooking updateTxn(HospitalBooking booking);
	List<HospitalBooking> getAllBookings();
}

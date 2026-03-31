package com.schedulink.system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.system.entity.ConsultantBooking;
import com.schedulink.system.entity.HospitalBooking;
import com.schedulink.system.repository.ConsultantBookingRepository;

@Repository
public class ConsultantBookingDaoImpl implements ConsultantBookingDao{
	
	@Autowired
	private ConsultantBookingRepository consultantBookingRepository;
	
	
	
	@Override
	public ConsultantBooking saveTxn(ConsultantBooking booking) {
		return consultantBookingRepository.save(booking);
	}
	
	@Override
	public Optional<ConsultantBooking> getConsultantBookingByBookingId(String bookingId){
		return consultantBookingRepository
				.findByBookingId(bookingId);
	}
	
	@Override
	public ConsultantBooking updateTxn(ConsultantBooking booking) {
		return consultantBookingRepository.save(booking);
	}
	
	@Override
	public List<ConsultantBooking> getAllBookings(){
		return consultantBookingRepository
				.findAll();
	}

}

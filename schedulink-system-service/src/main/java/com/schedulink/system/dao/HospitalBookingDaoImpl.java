package com.schedulink.system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.system.entity.HospitalBooking;
import com.schedulink.system.repository.HospitalBookingRepository;

@Repository
public class HospitalBookingDaoImpl implements HospitalBookingDao{
		
	
		@Autowired
		private HospitalBookingRepository hospitalBookingRepository;
		
		@Override
		public HospitalBooking saveTxn(HospitalBooking booking) {
			return hospitalBookingRepository.save(booking);
		}
		
		@Override
		public Optional<HospitalBooking> getHospitalBookingByBookingId(String bookingId){
			return hospitalBookingRepository
					.findByBookingId(bookingId);
		}
		
		@Override
		public HospitalBooking updateTxn(HospitalBooking booking) {
			return hospitalBookingRepository.save(booking);
		}
		
		@Override
		public List<HospitalBooking> getAllBookings(){
			return hospitalBookingRepository
					.findAll();
		}
}

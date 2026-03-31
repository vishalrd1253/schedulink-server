package com.schedulink.consultant.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.schedulink.consultant.entity.Consultant;
import com.schedulink.consultant.entity.Schedule;
import com.schedulink.consultant.entity.TimeSlot;
import com.schedulink.consultant.repository.ConsultantRepository;
import com.schedulink.consultant.repository.ScheduleRepository;
import com.schedulink.consultant.repository.TimeSlotRepository;

@Repository
public class ConsultantDaoImpl implements ConsultantDao{
		
	
		@Autowired
		private ConsultantRepository consultantRepository;
		
		@Autowired
		private TimeSlotRepository timeSlotRepository;
		
		@Autowired
		private ScheduleRepository scheduleRepository;
		
		@Override
		public boolean isIdExists(String email) {
			return consultantRepository.existsById(email);
		}
		
		
		@Override
		public Consultant saveConsultant(Consultant consultant) {
			return consultantRepository.save(consultant);
		}
		
		
		@Override
		public Consultant updateConsultant(Consultant consultant) {
			return consultantRepository.save(consultant);
		}
		
		@Override
		public Optional<Consultant> getConsultantById(String email){
			return consultantRepository
					.findById(email);
		}
		
		@Override
		public Optional<Consultant> getConsultantByConsultantId(String consultantId){
			return consultantRepository
					.findByConsultantId(consultantId);
		}
		
		
		@Override
		public List<Consultant> getAllConsultant(){
			return consultantRepository
					.findAll();
		}
		
		
		@Override
		public Optional<Schedule> getScheduleById(Long id){
			return scheduleRepository
					.findById(id);
		}
		
		@Override
		public Schedule updateSchedule(Schedule schedule) {
			return scheduleRepository
					.save(schedule);
		}
		
		
		@Override
		public Optional<TimeSlot> getTimeSlotById(Long id){
			return timeSlotRepository
					.findById(id);
		}
		
		@Override
		public TimeSlot updateTimeSlot(TimeSlot slot) {
			return timeSlotRepository
					.save(slot);
		}
		
		@Override
		public Optional<TimeSlot> getSlotByBookingId(String bookingId) {
			return timeSlotRepository
					.findByBookingId(bookingId);
		}
}

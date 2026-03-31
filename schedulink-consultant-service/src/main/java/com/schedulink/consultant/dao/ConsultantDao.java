package com.schedulink.consultant.dao;

import java.util.List;
import java.util.Optional;

import com.schedulink.consultant.entity.Consultant;
import com.schedulink.consultant.entity.Schedule;
import com.schedulink.consultant.entity.TimeSlot;

public interface ConsultantDao {
	boolean isIdExists(String email);
	Consultant saveConsultant(Consultant consultant);
	Optional<Consultant> getConsultantById(String email);
	Optional<Consultant> getConsultantByConsultantId(String email);
	Consultant updateConsultant(Consultant consultant);
	Optional<Schedule> getScheduleById(Long id);
	Schedule updateSchedule(Schedule schedule);
	Optional<TimeSlot> getTimeSlotById(Long id);
	TimeSlot updateTimeSlot(TimeSlot slot);
	List<Consultant> getAllConsultant();
	Optional<TimeSlot> getSlotByBookingId(String bookingId);
}

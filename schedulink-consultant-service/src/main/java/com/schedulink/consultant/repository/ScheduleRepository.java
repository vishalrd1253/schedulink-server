package com.schedulink.consultant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.consultant.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long>{

}

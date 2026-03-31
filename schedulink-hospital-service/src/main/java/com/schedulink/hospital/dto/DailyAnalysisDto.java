package com.schedulink.hospital.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DailyAnalysisDto {
	
	private Integer doctors;
	private Integer appointements;
	private Integer emergencyAppointments=0;
	
	private List<TodayAppointmentDto> todayAppointment=new ArrayList<>();
	

}

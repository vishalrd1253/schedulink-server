package com.schedulink.hospital.dto;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TodayAppointmentDto {

    private Long slotId;
    private String bookingId;
    private LocalTime startTime;
    private String type;
    private String userName;
    
    private String status;

    private String doctorName;
    private String speciality;
}
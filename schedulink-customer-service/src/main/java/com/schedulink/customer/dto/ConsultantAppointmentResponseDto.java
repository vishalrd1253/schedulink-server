package com.schedulink.customer.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultantAppointmentResponseDto {

    private String id;
    private String bookingId;

    private String consultantName;
    private String consultantAddress;

    private LocalDate date;
    private LocalTime startTime;

    private String otp;
    private String type;
}
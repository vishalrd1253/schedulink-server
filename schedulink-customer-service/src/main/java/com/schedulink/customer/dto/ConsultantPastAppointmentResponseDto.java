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
public class ConsultantPastAppointmentResponseDto {

    private String id;
    private String bookingId;

    private String consultantName;
    private String consultantEmail;
    private String consultantAddress;

    private Long slotId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    private String type;
    private String status;

    private Double price;

    private String otp;
}
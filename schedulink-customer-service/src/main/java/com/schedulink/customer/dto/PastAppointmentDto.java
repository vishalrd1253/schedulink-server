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
public class PastAppointmentDto {

    private String id;

    // Hospital Details
    private String hospitalEmail;
    private String hospitalName;
    private String hospitalAddress;

    // Doctor Details
    private String doctorName;
    private String speciality;

    // Slot Details
    private Long slotId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String type;
    private String status;

    // Payment
    private Double price;

    // Booking Info
    private String bookingId;

    
}
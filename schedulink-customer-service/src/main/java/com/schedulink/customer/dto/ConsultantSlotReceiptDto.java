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
public class ConsultantSlotReceiptDto {

    // 🔹 Consultant Details
    private String consultantEmail;
    private String consultantName;
    private String consultantAddress;

    // 🔹 Slot Details
    private Long slotId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String type;
    private String status;

    // 🔹 Booking Details
    private Double price;
    private String bookingId;
    private String otp;
}
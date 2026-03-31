package com.schedulink.system.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultantBookingDto {

    private String txnId;
    private Long slotId;
    private String status;
    private Double price;
    private String consultantEmail;
    private String otp;
    private String customerId;
    private String bookingId;
    private LocalDateTime timestamp;
}
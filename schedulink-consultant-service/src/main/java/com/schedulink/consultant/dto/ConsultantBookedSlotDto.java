package com.schedulink.consultant.dto;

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
public class ConsultantBookedSlotDto {
	private Long slotId;

    private LocalTime startTime;

    private LocalTime endTime;

    private String status;

    private String type;

    private Double price;
    
    private String bookingId;
    
    private String name;
    
    private String email;
    
    private LocalDate date;
    
}

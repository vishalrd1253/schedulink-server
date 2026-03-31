package com.schedulink.consultant.dto;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimeSlotDto {

    private Long slotId;

    private LocalTime startTime;

    private LocalTime endTime;

    private String status;

    private String type;

    private Double price;
}
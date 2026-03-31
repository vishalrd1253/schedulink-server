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
public class TimeSlotResponseDto {

    private Long slotId;

    private LocalTime startTime;

    private LocalTime endTime;

    private String status;

    private String type;

    private String userName;

    private String bookingId;
}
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
public class ConsultantResponseDto {

    private String email;
    private String name;
    private String requestId;
    private String userId;
    private LocalDateTime createdAt;
}
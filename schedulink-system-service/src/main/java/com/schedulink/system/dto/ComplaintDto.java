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
public class ComplaintDto {

    private String id;
    private String userEmail;
    private String userName;
    private String serviceType;
    private String serviceEmail;
    private String serviceName;
    private String comment;
    private LocalDateTime createdAt;
}
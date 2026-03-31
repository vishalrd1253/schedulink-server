package com.schedulink.consultant.dto;


import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultantRequestDto {

    private String requestId;

    private String email;

    private String name;

    private String address;

    private String pincode;

    private String specialization;

    private List<String> qualifications;

    private String status;

    private LocalDateTime createdAt;
}

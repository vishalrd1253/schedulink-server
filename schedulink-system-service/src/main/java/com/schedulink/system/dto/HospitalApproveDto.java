package com.schedulink.system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalApproveDto {

    
    private String email;

    
    private String name;

    
    private String requestId;
}
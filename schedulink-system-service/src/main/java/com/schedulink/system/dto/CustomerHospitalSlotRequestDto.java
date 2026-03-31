package com.schedulink.system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerHospitalSlotRequestDto {

    
    private Long slotId;

    private String hospitalEmail;

    
    private String hospitalName;

    
    private String userName;

    private String hospitalAddress;
    
    private String userEmail;
}
package com.schedulink.consultant.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultantDto {

    private String email;

    private String name;

    private String address;

    private String pincode;

    private Double rating;
    
    private String specialization;
}
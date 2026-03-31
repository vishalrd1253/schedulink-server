package com.schedulink.system.dto;

import java.util.List;

import lombok.Data;

@Data
public class RequestDoctorResponseDto {

    private String name;
    private String speciality;
    private List<String> qualifications;
}
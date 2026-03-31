package com.schedulink.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerConsultantSlotRequestDto {

    private Long slotId;

    private String consultantEmail;

    private String consultantName;

    private String consultantAddress;

    private String userName;

    private String userEmail;
}
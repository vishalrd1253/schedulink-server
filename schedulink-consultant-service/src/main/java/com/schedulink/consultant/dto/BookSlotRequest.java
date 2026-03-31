package com.schedulink.consultant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookSlotRequest {
    private Long slotId;
    private String userName;
    private String userEmail;
}
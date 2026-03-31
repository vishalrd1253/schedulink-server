package com.schedulink.customer.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerTransactionDto {

    private String txnId;

    private String service;

    private Double price;

    private String type; // CREDIT / DEBIT

    private String remark;

    private LocalDateTime timestamp;
}
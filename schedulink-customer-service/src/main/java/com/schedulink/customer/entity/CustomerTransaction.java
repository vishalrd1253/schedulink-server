package com.schedulink.customer.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customer_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerTransaction {

    @Id
    private String txnId;

    
    private String bookingId;

    
    private String service;

    
    private Double price;

    
    private String type;

    
    private String remark;

    
    private LocalDateTime timestamp;

    
    @ManyToOne
    @JoinColumn(name = "customer_email")
    private CustomerEntity customer;

    
    @PrePersist
    public void prePersist() {
        if (this.txnId == null) {
            this.txnId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
        if (this.timestamp == null) {
            this.timestamp = LocalDateTime.now();
        }
    }
}
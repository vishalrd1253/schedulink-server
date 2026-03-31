package com.schedulink.system.entity;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hospital_bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalBooking {

    @Id
    @Column(name = "txn_id", nullable = false, updatable = false)
    private String txnId;

    @Column(name = "slot_id", nullable = false)
    private Long slotId;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "price")
    private Double price;

    @Column(name = "hospital_email", nullable = false)
    private String hospitalEmail;

    @Column(name = "otp")
    private String otp;
    
    @Column(name = "customer_id")
    private String customerId;
    
    @Column(name = "booking_id")
    private String bookingId;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime timestamp;

    
    @PrePersist
    public void generateTxnAndOtp() {

        
        if (this.txnId == null) {
            this.txnId = "TXN-" + UUID.randomUUID().toString();
        }

       
        if (this.otp == null) {
            Random random = new Random();
            int otpValue = 100000 + random.nextInt(900000);
            this.otp = String.valueOf(otpValue);
        }

        
        if (this.status == null) {
            this.status = "BOOKED";
        }
    }
}
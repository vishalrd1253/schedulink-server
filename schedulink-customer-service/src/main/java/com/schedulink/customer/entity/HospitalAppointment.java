package com.schedulink.customer.entity;

import java.time.LocalDate;
import java.time.LocalTime;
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
@Table(name = "hospital_appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalAppointment {

    @Id
    private String id;

    // Hospital Details
    private String hospitalEmail;
    private String hospitalName;
    private String hospitalAddress;

    // Doctor Details
    private String doctorName;
    private String speciality;

    // Slot Details
    private Long slotId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String type;
    private String status;

    // Payment
    private Double price;

    // Booking Info
    private String bookingId;
    private String otp;

    // 🔗 Relation with Customer
    @ManyToOne
    @JoinColumn(name = "customer_email")
    private CustomerEntity customer;

    @PrePersist
    public void generateId() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString();
        }
    }
}
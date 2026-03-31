package com.schedulink.system.entity;

import java.time.LocalDateTime;
import java.util.UUID;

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
@Table(name = "complaints")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Complaint {

    @Id
    @Column(nullable = false, updatable = false)
    private String id;

    // 🔹 User Details
    @Column(nullable = false)
    private String userEmail;

    @Column(nullable = false)
    private String userName;

    // 🔹 Service Details (Hospital / Consultant)
    @Column(nullable = false)
    private String serviceType;   // HOSPITAL / CONSULTANT

    @Column(nullable = false)
    private String serviceEmail;

    @Column(nullable = false)
    private String serviceName;

    // 🔹 Complaint
    @Column(nullable = false, length = 1000)
    private String comment;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void generateDefaults() {
        if (this.id == null) {
            this.id = "CMP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}
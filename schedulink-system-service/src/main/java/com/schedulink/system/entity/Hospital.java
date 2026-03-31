package com.schedulink.system.entity;

import java.time.LocalDateTime;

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
@Table(name = "hospitals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hospital {

    @Id
    @Column(nullable = false, unique = true)
    private String email;

    
    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String requestId;

    @Column(nullable = false, unique = true)
    private String userId;

    @Column(nullable = false)
    private LocalDateTime createdAt=LocalDateTime.now();
    
    
    @PrePersist
    public void setCreatedAt() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}
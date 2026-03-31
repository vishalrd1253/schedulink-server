package com.schedulink.consultant.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "consultants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Consultant {

    @Id
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(nullable = false, unique = true)
    private String email;

    @Column(unique = true, nullable = false, updatable = false)
    private String consultantId;

    @NotBlank(message = "Consultant name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Pincode is required")
    private String pincode;

    @NotBlank(message = "Password is required")
    private String password;

    private String specialization;

    // ✅ Qualifications (simple array)
    @Builder.Default
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
        name = "consultant_qualifications",
        joinColumns = @JoinColumn(name = "consultant_email")
    )
    @Column(name = "qualification")
    private List<String> qualifications = new ArrayList<>();

    // ✅ Reviews
    @Builder.Default
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
        name = "consultant_reviews",
        joinColumns = @JoinColumn(name = "consultant_email")
    )
    private List<Review> reviews = new ArrayList<>();

    // ✅ Schedules (like doctor)
    @Builder.Default
    @OneToMany(mappedBy = "consultant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Schedule> schedules = new ArrayList<>();

    // Rating fields
    @Builder.Default
    private Integer totalRating = 0;

    @Builder.Default
    private Integer totalReviews = 0;

    @Builder.Default
    private Double rating = 0.0;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void generateConsultantId() {
        if (this.consultantId == null) {
            this.consultantId = "CONS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }
}
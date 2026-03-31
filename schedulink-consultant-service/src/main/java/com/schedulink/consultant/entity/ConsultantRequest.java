package com.schedulink.consultant.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultantRequest {

    @Id
    private String requestId;

    @Email
    private String email;

    @NotBlank
    private String name;

    @NotBlank
    private String address;

    @Pattern(regexp = "\\d{6}")
    private String pincode;

    // ✅ Specialization
    @NotBlank
    private String specialization;

    // ✅ Qualifications
    @Builder.Default
    @ElementCollection
    @CollectionTable(
        name = "consultant_request_qualifications",
        joinColumns = @JoinColumn(name = "request_id")
    )
    @Column(name = "qualification")
    private List<String> qualifications = new ArrayList<>();

    // Status tracking
    @Builder.Default
    private String status = "PENDING";

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @PrePersist
    public void generateRequestId() {
        if (this.requestId == null) {
            this.requestId = "CONS-REQ-" + UUID.randomUUID().toString();
        }
    }
}
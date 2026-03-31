package com.schedulink.consultant.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
public class RegistrationSession {

    @Id
    private String sessionId;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String otp;

    private LocalDateTime expiryDeadline;

    private String name;

    private String address;

    @Pattern(regexp = "\\d{6}", message = "Pincode must be 6 digits")
    private String pincode;

    // ✅ Specialization
    private String specialization;

    // ✅ Qualifications (array)
    @Builder.Default
    @ElementCollection
    @CollectionTable(
        name = "consultant_session_qualifications",
        joinColumns = @JoinColumn(name = "session_id")
    )
    @Column(name = "qualification")
    private List<String> qualifications = new ArrayList<>();
}
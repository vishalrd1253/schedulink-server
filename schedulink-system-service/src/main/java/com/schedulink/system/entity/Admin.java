package com.schedulink.system.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "admins")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admin {

    @Id
    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(name = "transaction_password", nullable = false)
    private String transactionPassword;

    // 🔹 Allowed IPs
    @Builder.Default
    @ElementCollection
    @CollectionTable(
        name = "admin_allowed_ips",
        joinColumns = @JoinColumn(name = "admin_username")
    )
    @Column(name = "ip_address")
    private List<String> allowedIps = new ArrayList<>();
}
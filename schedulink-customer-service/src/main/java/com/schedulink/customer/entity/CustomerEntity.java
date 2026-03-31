package com.schedulink.customer.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerEntity {

    @Id
    @Column(name = "email", nullable = false, unique = true)
    private String email; 

    
    @Column(name = "full_name", nullable = false)
    private String fullName;

    
    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "address")
    private String address;

    @Column(name = "pincode")
    private String pincode;

    
    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private WalletEntity wallet;

    @Version
    private Integer version;
    
    
    @Builder.Default
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HospitalAppointment> appointments=new ArrayList<>();
    
    @Builder.Default
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerTransaction> transactions = new java.util.ArrayList<>();
    
    @Builder.Default
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PastAppointment> pastAppointments = new ArrayList<>();
    
    @Builder.Default
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConsultantAppointment> consultantAppointments = new ArrayList<>();
    
    
    @Builder.Default
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConsultantPastAppointment> consultantPastAppointments = new ArrayList<>();
    
    @Builder.Default
    @ElementCollection
    @CollectionTable(name = "customer_saved_emails",
            joinColumns = @JoinColumn(name = "customer_email"))
    @Column(name = "saved_email")
    private Set<String> savedEmails = new HashSet<>();

    
    @PrePersist
    public void createWalletIfNotPresent() {
        if (this.wallet == null) {
            WalletEntity wallet = WalletEntity.builder()
                    .balance(1000.0)
                    .reserved(0.0)
                    .customer(this)
                    .build();

            this.wallet = wallet;
        }
    }
}
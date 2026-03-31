package com.schedulink.customer.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "wallets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WalletEntity {

    @Id
    @Column(name = "email")
    private String email; 

    @Column(name = "balance", nullable = false)
    @Builder.Default
    private Double balance=0.0;

    @Column(name = "reserved", nullable = false)
    private Double reserved;

    
    @OneToOne
    @MapsId
    @JoinColumn(name = "email")
    private CustomerEntity customer;
}
package com.schedulink.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schedulink.customer.entity.WalletEntity;

public interface WalletRepository extends JpaRepository<WalletEntity, String>{

}

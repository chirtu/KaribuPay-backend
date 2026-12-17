package com.karibupay.backend.merchant.repository;

import com.karibupay.backend.merchant.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MerchantRepository
        extends JpaRepository<Merchant, UUID> {

    boolean existsByRegistrationNumber(
        String registrationNumber
    );
}
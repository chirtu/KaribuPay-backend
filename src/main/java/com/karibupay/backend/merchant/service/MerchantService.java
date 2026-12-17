
package com.karibupay.backend.merchant.service;

import com.karibupay.backend.merchant.dto.*;
import com.karibupay.backend.merchant.entity.Merchant;
import com.karibupay.backend.merchant.repository.MerchantRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class MerchantService {

    private final MerchantRepository repository;

    public MerchantService(MerchantRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public MerchantResponse register(MerchantRequest request) {

        String registrationNumber =
            request.registrationNumber().trim()
                .toUpperCase(Locale.ROOT);

        if (repository.existsByRegistrationNumber(
                registrationNumber)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Merchant already registered"
            );
        }

        Merchant merchant = new Merchant(
            request.businessName().trim(),
            registrationNumber,
            request.email().trim().toLowerCase(Locale.ROOT),
            request.phoneNumber().trim(),
            request.businessType()
        );

        return toResponse(repository.save(merchant));
    }

    @Transactional(readOnly = true)
    public List<MerchantResponse> getAllMerchants() {

        return repository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public MerchantResponse getMerchant(UUID id) {

        Merchant merchant = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Merchant not found"
            ));

        return toResponse(merchant);
    }

    private MerchantResponse toResponse(Merchant merchant) {

        return new MerchantResponse(
            merchant.getId(),
            merchant.getBusinessName(),
            merchant.getRegistrationNumber(),
            merchant.getEmail(),
            merchant.getPhoneNumber(),
            merchant.getBusinessType(),
            merchant.getStatus(),
            merchant.getCreatedAt()
        );
    }
}

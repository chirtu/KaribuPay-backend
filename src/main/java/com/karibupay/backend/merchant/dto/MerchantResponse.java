package com.karibupay.backend.merchant.dto;

import java.util.UUID;
import java.time.Instant;
import com.karibupay.backend.merchant.enums.*;

public record MerchantResponse(

    UUID id,
    String businessName,
    String registrationNumber,
    String email,
    String phoneNumber,
    BusinessType businessType,
    MerchantStatus status,
    Instant createdAt

) {}
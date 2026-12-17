package com.karibupay.backend.merchant.dto;

import jakarta.validation.constraints.*;
import com.karibupay.backend.merchant.enums.BusinessType;

public record MerchantRequest(

    @NotBlank String businessName,

    @NotBlank String registrationNumber,

    @NotBlank @Email String email,

    @NotBlank String phoneNumber,

    @NotNull BusinessType businessType

) {}
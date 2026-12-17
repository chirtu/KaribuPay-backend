package com.karibupay.backend.merchant.dto;

import jakarta.validation.constraints.NotBlank;

public record BranchRequest(

    @NotBlank String branchName,
    @NotBlank String branchCode,
    @NotBlank String region,
    @NotBlank String address

) {}
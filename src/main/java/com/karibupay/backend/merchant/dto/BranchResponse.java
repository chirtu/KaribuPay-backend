package com.karibupay.backend.merchant.dto;

import java.util.UUID;

public record BranchResponse(

    UUID id,
    UUID merchantId,
    String branchName,
    String branchCode,
    String region,
    String address,
    boolean active

) {}
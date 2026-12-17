
package com.karibupay.backend.merchant.service;

import com.karibupay.backend.merchant.dto.*;
import com.karibupay.backend.merchant.entity.*;
import com.karibupay.backend.merchant.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class BranchService {

    private final BranchRepository branchRepository;
    private final MerchantRepository merchantRepository;

    public BranchService(
        BranchRepository branchRepository,
        MerchantRepository merchantRepository) {

        this.branchRepository = branchRepository;
        this.merchantRepository = merchantRepository;
    }

    @Transactional
    public BranchResponse register(
        UUID merchantId, BranchRequest request) {

        Merchant merchant = merchantRepository
            .findById(merchantId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Merchant not found"
            ));

        String branchCode = request.branchCode()
            .trim().toUpperCase(Locale.ROOT);

        if (branchRepository.existsByBranchCode(branchCode)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Branch code already exists"
            );
        }

        Branch branch = new Branch(
            merchant,
            request.branchName(),
            branchCode,
            request.region(),
            request.address()
        );

        return toResponse(branchRepository.save(branch));
    }

    @Transactional(readOnly = true)
    public List<BranchResponse> getBranches(UUID merchantId) {

        if (!merchantRepository.existsById(merchantId)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Merchant not found"
            );
        }

        return branchRepository
            .findByMerchant_Id(merchantId)
            .stream()
            .map(this::toResponse)
            .toList();
    }

    private BranchResponse toResponse(Branch branch) {

        return new BranchResponse(
            branch.getId(),
            branch.getMerchant().getId(),
            branch.getBranchName(),
            branch.getBranchCode(),
            branch.getRegion(),
            branch.getAddress(),
            branch.isActive()
        );
    }
}

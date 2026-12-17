package com.karibupay.backend.merchant.repository;

import com.karibupay.backend.merchant.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BranchRepository
        extends JpaRepository<Branch, UUID> {

    List<Branch> findByMerchant_Id(UUID merchantId);

    boolean existsByBranchCode(String branchCode);
}
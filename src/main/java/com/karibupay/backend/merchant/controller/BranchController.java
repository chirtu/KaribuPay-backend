
package com.karibupay.backend.merchant.controller;

import com.karibupay.backend.merchant.dto.*;
import com.karibupay.backend.merchant.service.BranchService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/merchants/{merchantId}/branches")
public class BranchController {

    private final BranchService service;

    public BranchController(BranchService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BranchResponse register(
        @PathVariable UUID merchantId,
        @Valid @RequestBody BranchRequest request) {

        return service.register(merchantId, request);
    }

    @GetMapping
    public List<BranchResponse> getBranches(
        @PathVariable UUID merchantId) {

        return service.getBranches(merchantId);
    }
}

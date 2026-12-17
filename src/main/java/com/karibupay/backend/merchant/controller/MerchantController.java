
package com.karibupay.backend.merchant.controller;

import com.karibupay.backend.merchant.dto.*;
import com.karibupay.backend.merchant.service.MerchantService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/merchants")
public class MerchantController {

    private final MerchantService service;

    public MerchantController(MerchantService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MerchantResponse register(
        @Valid @RequestBody MerchantRequest request) {

        return service.register(request);
    }

    @GetMapping
    public List<MerchantResponse> getAllMerchants() {

        return service.getAllMerchants();
    }

    @GetMapping("/{id}")
    public MerchantResponse getMerchant(
        @PathVariable UUID id) {

        return service.getMerchant(id);
    }
}

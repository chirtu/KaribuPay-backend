package com.karibupay.backend.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(
     @NotBlank String fullName,
    @NotBlank @Email String email,
    @NotBlank String country,
    @NotBlank String phoneNumber) {

    

   
}

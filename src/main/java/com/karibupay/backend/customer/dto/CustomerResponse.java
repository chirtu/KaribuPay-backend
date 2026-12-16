
package com.karibupay.backend.customer.dto;

import java.util.UUID;

public record CustomerResponse(
    UUID id,
    String fullName,
    String email,
    String country,
    String phoneNumber,
    boolean active
) {
}

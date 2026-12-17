
package com.karibupay.backend.merchant.entity;

import jakarta.persistence.*;
import java.util.UUID;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.karibupay.backend.merchant.enums.*;

@Entity
@Table(name = "merchants")
public class Merchant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String businessName;

    @Column(nullable = false, unique = true)
    private String registrationNumber;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BusinessType businessType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MerchantStatus status = MerchantStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @OneToMany(mappedBy = "merchant")
    private List<Branch> branches = new ArrayList<>();

    protected Merchant() {
    }

    public Merchant(String businessName,
                    String registrationNumber,
                    String email,
                    String phoneNumber,
                    BusinessType businessType) {
        this.businessName = businessName;
        this.registrationNumber = registrationNumber;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.businessType = businessType;
    }

    public UUID getId() {
        return id;
    }

    public String getBusinessName() {
        return businessName;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public BusinessType getBusinessType() {
        return businessType;
    }

    public MerchantStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public List<Branch> getBranches() {
        return branches;
    }
}

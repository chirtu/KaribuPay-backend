package com.karibupay.backend.customer.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karibupay.backend.customer.entity.Customer;


public interface CustomerRepository  extends  JpaRepository<Customer,UUID>{

    boolean existsByEmail(String email);
} 
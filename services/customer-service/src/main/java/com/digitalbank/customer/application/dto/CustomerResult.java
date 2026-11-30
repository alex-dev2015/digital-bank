package com.digitalbank.customer.application.dto;

import com.digitalbank.customer.domain.model.Customer;
import com.digitalbank.customer.domain.model.CustomerStatus;

import java.time.Instant;
import java.util.UUID;

public record CustomerResult(
        UUID id,
        String name,
        String email,
        CustomerStatus status,
        Instant createdAt
) {

    public static CustomerResult from(Customer customer) {
        return new CustomerResult(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getStatus(),
                customer.getCreatedAt()
        );
    }
}
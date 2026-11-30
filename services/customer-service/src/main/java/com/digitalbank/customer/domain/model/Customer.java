package com.digitalbank.customer.domain.model;

import com.digitalbank.customer.domain.valueobject.Cpf;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

public class Customer {

    private final UUID id;
    private final String name;
    private final Cpf cpf;
    private final String email;
    private final LocalDate birthDate;
    private CustomerStatus status;
    private final Instant createdAt;

    private Customer(
            UUID id,
            String name,
            Cpf cpf,
            String email,
            LocalDate birthDate,
            CustomerStatus status,
            Instant createdAt
    ) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name).strip();
        this.cpf = Objects.requireNonNull(cpf);
        this.email = Objects.requireNonNull(email)
                .strip()
                .toLowerCase(Locale.ROOT);
        this.birthDate = Objects.requireNonNull(birthDate);
        this.status = Objects.requireNonNull(status);
        this.createdAt = Objects.requireNonNull(createdAt);

        validate();
    }

    public static Customer create(
            String name,
            Cpf cpf,
            String email,
            LocalDate birthDate
    ) {
        return new Customer(
                UUID.randomUUID(),
                name,
                cpf,
                email,
                birthDate,
                CustomerStatus.ACTIVE,
                Instant.now()
        );
    }

    public static Customer restore(
            UUID id,
            String name,
            Cpf cpf,
            String email,
            LocalDate birthDate,
            CustomerStatus status,
            Instant createdAt
    ) {
        return new Customer(
                id,
                name,
                cpf,
                email,
                birthDate,
                status,
                createdAt
        );
    }

    private void validate() {

        if (name.length() < 3 || name.length() > 150) {
            throw new IllegalArgumentException("Nome de Cliente Inválido!");
        }

        if (email.length() > 254 || !email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Email inválido");
        }

        if (birthDate.isAfter(
                LocalDate.now(java.time.ZoneOffset.UTC).minusYears(18))) {

            throw new IllegalArgumentException(
                    "O cliente deve ter, no mínimo, 18 anos de idade."
            );
        }
    }

    public void block() {
        this.status = CustomerStatus.BLOCKED;
    }

    public void activate() {
        this.status = CustomerStatus.ACTIVE;
    }

    public void deactivate() {
        this.status = CustomerStatus.INACTIVE;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Cpf getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
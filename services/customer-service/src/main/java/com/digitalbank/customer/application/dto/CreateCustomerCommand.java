package com.digitalbank.customer.application.dto;

import java.time.LocalDate;

public record CreateCustomerCommand(
        String name,
        String cpf,
        String email,
        LocalDate birthDate
) {}
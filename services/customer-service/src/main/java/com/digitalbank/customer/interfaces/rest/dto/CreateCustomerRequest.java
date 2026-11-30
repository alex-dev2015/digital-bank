package com.digitalbank.customer.interfaces.rest.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateCustomerRequest(

        @NotBlank
        @Size(min = 3, max = 150)
        String name,

        @NotBlank
        String cpf,

        @NotBlank
        @Email
        @Size(max = 254)
        String email,

        @NotNull
        @Past
        LocalDate birthDate

) {}
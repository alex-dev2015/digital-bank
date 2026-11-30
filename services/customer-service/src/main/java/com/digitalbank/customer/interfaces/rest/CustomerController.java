package com.digitalbank.customer.interfaces.rest;

import com.digitalbank.customer.application.dto.CreateCustomerCommand;
import com.digitalbank.customer.application.dto.CustomerResult;
import com.digitalbank.customer.application.port.in.CreateCustomerUseCase;
import com.digitalbank.customer.interfaces.rest.dto.CreateCustomerRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CreateCustomerUseCase createCustomerUseCase;

    public CustomerController(
            CreateCustomerUseCase createCustomerUseCase
    ) {
        this.createCustomerUseCase = createCustomerUseCase;
    }

    @PostMapping
    public ResponseEntity<CustomerResult> create(
            @Valid @RequestBody CreateCustomerRequest request
    ) {

        var command = new CreateCustomerCommand(
                request.name(),
                request.cpf(),
                request.email(),
                request.birthDate()
        );

        var response = createCustomerUseCase.execute(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
package com.digitalbank.customer.domain.exception;

public class CustomerAlreadyExistsException extends RuntimeException {

    public CustomerAlreadyExistsException() {
        super("Cliente já cadastrado!");
    }
}
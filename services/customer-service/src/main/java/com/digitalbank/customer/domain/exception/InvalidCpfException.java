package com.digitalbank.customer.domain.exception;

public class InvalidCpfException extends RuntimeException{
    public InvalidCpfException() {
        super("CPF inválido!");
    }
}

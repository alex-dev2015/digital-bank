package com.digitalbank.customer.domain.valueobject;

import com.digitalbank.customer.domain.exception.InvalidCpfException;

public record Cpf(String value) {

    public Cpf {
        if (value == null) {
            throw new InvalidCpfException();
        }

        value = value.strip();

        if (!value.matches("[0-9]{11}|[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{2}")) {
            throw new InvalidCpfException();
        }

        value = value.replaceAll("[^0-9]", "");

        if (!isValid(value)) {
            throw new InvalidCpfException();
        }
    }

    private static boolean isValid(String cpf) {

        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        int firstDigit = calculateDigit(cpf, 9);
        int secondDigit = calculateDigit(cpf, 10);

        return firstDigit == Character.getNumericValue(cpf.charAt(9))
                && secondDigit == Character.getNumericValue(cpf.charAt(10));
    }

    private static int calculateDigit(String cpf, int length) {

        int sum = 0;

        for (int i = 0; i < length; i++) {
            sum += Character.getNumericValue(cpf.charAt(i))
                    * (length + 1 - i);
        }

        int remainder = sum % 11;

        return remainder < 2 ? 0 : 11 - remainder;
    }

    @Override
    public String toString() {
        return "***.***.***-**";
    }
}
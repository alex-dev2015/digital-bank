package com.digitalbank.customer.application.port.out;

import com.digitalbank.customer.domain.model.Customer;
import com.digitalbank.customer.domain.valueobject.Cpf;

public interface CustomerRepository {

    Customer save(Customer customer);

    boolean existsByCpf(Cpf cpf);

    boolean existsByEmail(String email);

}
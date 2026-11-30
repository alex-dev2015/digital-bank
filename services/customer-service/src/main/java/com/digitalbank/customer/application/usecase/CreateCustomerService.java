package com.digitalbank.customer.application.usecase;

import com.digitalbank.customer.application.dto.CreateCustomerCommand;
import com.digitalbank.customer.application.dto.CustomerResult;
import com.digitalbank.customer.application.port.in.CreateCustomerUseCase;
import com.digitalbank.customer.application.port.out.CustomerRepository;
import com.digitalbank.customer.domain.exception.CustomerAlreadyExistsException;
import com.digitalbank.customer.domain.model.Customer;
import com.digitalbank.customer.domain.valueobject.Cpf;

public class CreateCustomerService implements CreateCustomerUseCase {

    private final CustomerRepository repository;

    public CreateCustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public CustomerResult execute(CreateCustomerCommand command) {

        Customer customer = Customer.create(
                command.name(),
                new Cpf(command.cpf()),
                command.email(),
                command.birthDate()
        );

        if (repository.existsByCpf(customer.getCpf())) {
            throw new CustomerAlreadyExistsException();
        }

        if (repository.existsByEmail(customer.getEmail())) {
            throw new CustomerAlreadyExistsException();
        }

        Customer savedCustomer = repository.save(customer);

        return CustomerResult.from(savedCustomer);
    }
}
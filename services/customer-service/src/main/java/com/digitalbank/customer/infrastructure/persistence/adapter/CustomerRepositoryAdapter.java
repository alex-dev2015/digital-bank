package com.digitalbank.customer.infrastructure.persistence.adapter;

import com.digitalbank.customer.application.port.out.CustomerRepository;
import com.digitalbank.customer.domain.exception.CustomerAlreadyExistsException;
import com.digitalbank.customer.domain.model.Customer;
import com.digitalbank.customer.domain.valueobject.Cpf;
import com.digitalbank.customer.infrastructure.persistence.mapper.CustomerMapper;
import com.digitalbank.customer.infrastructure.persistence.repository.CustomerJpaRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepositoryAdapter implements CustomerRepository {

    private final CustomerJpaRepository repository;

    public CustomerRepositoryAdapter(CustomerJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Customer save(Customer customer) {

        try {
            var entity = CustomerMapper.toEntity(customer);
            var savedEntity = repository.saveAndFlush(entity);

            return CustomerMapper.toDomain(savedEntity);

        } catch (DataIntegrityViolationException exception) {

            Throwable cause = exception;

            while (cause != null) {

                if (cause instanceof
                        org.hibernate.exception.ConstraintViolationException violation) {

                    String constraint = violation.getConstraintName();

                    if ("uk_customers_cpf".equals(constraint)
                            || "uk_customers_email".equals(constraint)) {

                        throw new CustomerAlreadyExistsException();
                    }
                }

                cause = cause.getCause();
            }

            throw exception;
        }
    }

    @Override
    public boolean existsByCpf(Cpf cpf) {
        return repository.existsByCpf(cpf.value());
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
package com.digitalbank.customer.infrastructure.persistence.mapper;

import com.digitalbank.customer.domain.model.Customer;
import com.digitalbank.customer.domain.valueobject.Cpf;
import com.digitalbank.customer.infrastructure.persistence.entity.CustomerEntity;

public final class CustomerMapper {

    private CustomerMapper() {
    }

    public static CustomerEntity toEntity(Customer customer) {

        CustomerEntity entity = new CustomerEntity();

        entity.setId(customer.getId());
        entity.setName(customer.getName());
        entity.setCpf(customer.getCpf().value());
        entity.setEmail(customer.getEmail());
        entity.setBirthDate(customer.getBirthDate());
        entity.setStatus(customer.getStatus());
        entity.setCreatedAt(customer.getCreatedAt());

        return entity;
    }

    public static Customer toDomain(CustomerEntity entity) {

        return Customer.restore(
                entity.getId(),
                entity.getName(),
                new Cpf(entity.getCpf()),
                entity.getEmail(),
                entity.getBirthDate(),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }
}
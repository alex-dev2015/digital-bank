package com.digitalbank.customer.infrastructure.persistence.repository;

import com.digitalbank.customer.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerJpaRepository
        extends JpaRepository<CustomerEntity, UUID> {

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);

}
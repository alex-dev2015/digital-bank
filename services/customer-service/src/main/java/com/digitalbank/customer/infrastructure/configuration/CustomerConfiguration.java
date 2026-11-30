package com.digitalbank.customer.infrastructure.configuration;

import com.digitalbank.customer.application.port.in.CreateCustomerUseCase;
import com.digitalbank.customer.application.port.out.CustomerRepository;
import com.digitalbank.customer.application.usecase.CreateCustomerService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerConfiguration {

    @Bean
    public CreateCustomerUseCase createCustomerUseCase(
            CustomerRepository repository
    ) {

        return new CreateCustomerService(repository);
    }
}
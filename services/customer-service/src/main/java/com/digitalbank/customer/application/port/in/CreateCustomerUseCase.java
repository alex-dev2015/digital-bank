package com.digitalbank.customer.application.port.in;

import com.digitalbank.customer.application.dto.CreateCustomerCommand;
import com.digitalbank.customer.application.dto.CustomerResult;

public interface CreateCustomerUseCase {

    CustomerResult execute(CreateCustomerCommand command);

}
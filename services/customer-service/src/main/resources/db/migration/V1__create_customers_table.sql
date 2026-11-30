CREATE TABLE customers (

                           id UUID PRIMARY KEY,

                           name VARCHAR(150) NOT NULL,

                           cpf VARCHAR(11) NOT NULL,

                           email VARCHAR(254) NOT NULL,

                           birth_date DATE NOT NULL,

                           status VARCHAR(20) NOT NULL,

                           created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                           CONSTRAINT uk_customers_cpf UNIQUE (cpf),

                           CONSTRAINT uk_customers_email UNIQUE (email),

                           CONSTRAINT ck_customers_cpf
                               CHECK (cpf ~ '^[0-9]{11}$'),

    CONSTRAINT ck_customers_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'BLOCKED'))

);
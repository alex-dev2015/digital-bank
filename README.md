# Digital Bank

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Backend-6DB33F)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)
![Status](https://img.shields.io/badge/Status-Em%20desenvolvimento-yellow)

Plataforma bancária digital fictícia, desenvolvida com Java e Spring Boot para explorar desafios de engenharia de software aplicados ao mercado financeiro, como arquitetura distribuída, consistência de transações, segurança, concorrência e mensageria.

O projeto é desenvolvido incrementalmente, com foco em Domain-Driven Design (DDD), Arquitetura Hexagonal (Ports and Adapters), SOLID, Clean Code e testes automatizados.

> **Atenção:** projeto educacional e de portfólio. Não realiza operações financeiras reais. Utilize somente dados fictícios e mantenha a API em ambiente local enquanto a autenticação não estiver implementada.

## Sumário

- [Estado atual](#estado-atual)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Como executar](#como-executar)
- [Como testar a API](#como-testar-a-api)
- [Testes automatizados](#testes-automatizados)
- [Solução de problemas](#solução-de-problemas)
- [Roadmap](#roadmap)
- [Histórico de evolução](#histórico-de-evolução)

## Estado atual

**Etapa 01 — Customer Service: cadastro de clientes**

A primeira entrega funcional contempla o cadastro de clientes por meio de uma API REST, com persistência em PostgreSQL.

- [x] Criação do microsserviço `customer-service`
- [x] Cadastro de clientes
- [x] Validação e normalização de CPF por meio de Value Object
- [x] Validação de dados cadastrais e idade mínima de 18 anos (regra do MVP)
- [x] Verificação de duplicidade de CPF e e-mail
- [x] Restrições de unicidade no banco de dados
- [x] Separação entre domínio e persistência
- [x] Versionamento do banco com Flyway
- [x] Tratamento padronizado de erros HTTP
- [ ] Consulta, atualização e gerenciamento de status de clientes

O cadastro inicial atribui um identificador UUID e o status `ACTIVE` ao cliente. O CPF não é incluído na resposta da API.

## Tecnologias

| Tecnologia | Finalidade |
| --- | --- |
| Java 21 LTS | Linguagem principal |
| Spring Boot | Aplicação e API REST |
| Spring Data JPA / Hibernate | Persistência |
| Jakarta Validation | Validação de entrada |
| PostgreSQL 16 | Banco de dados |
| Flyway | Migrations e versionamento do banco |
| Docker Compose | Infraestrutura local |
| Maven / Maven Wrapper | Build e dependências |
| Spring Boot Actuator | Verificação de saúde da aplicação |
| Lombok | Redução de código repetitivo na infraestrutura |
| JUnit 5 e Mockito | Estratégia de testes unitários |

Kafka, Redis, Keycloak, Angular e demais componentes distribuídos fazem parte do roadmap e não são necessários para executar a entrega atual.

## Arquitetura

O Customer Service segue a Arquitetura Hexagonal, isolando regras de negócio dos detalhes de frameworks, HTTP e persistência.

```mermaid
flowchart LR
    HTTP[HTTP Client] --> CTRL[CustomerController]
    CTRL --> IN[CreateCustomerUseCase]
    IN --> APP[CreateCustomerService]
    APP --> DOMAIN[Customer / Cpf]
    APP --> OUT[CustomerRepository Port]
    ADAPTER[CustomerRepositoryAdapter] -. implementa .-> OUT
    ADAPTER --> JPA[CustomerJpaRepository]
    JPA --> DB[(PostgreSQL)]
```

| Camada | Responsabilidade |
| --- | --- |
| `domain` | Entidades, Value Objects e regras de negócio |
| `application` | Casos de uso, DTOs e contratos de entrada e saída |
| `infrastructure` | Adaptadores de persistência, JPA e configuração do Spring |
| `interfaces` | Controllers REST, validação de entrada e tratamento de exceções |

O domínio não depende de Spring ou JPA. A entidade de persistência é separada da entidade de domínio, e o Flyway controla o esquema do banco. Restrições `UNIQUE` complementam as verificações de duplicidade da aplicação.

## Estrutura do projeto

```text
digital-bank/
├── services/
│   └── customer-service/
│       ├── .mvn/
│       ├── mvnw
│       ├── mvnw.cmd
│       ├── pom.xml
│       └── src/
│           ├── main/
│           │   ├── java/com/digitalbank/customer/
│           │   │   ├── domain/
│           │   │   ├── application/
│           │   │   ├── infrastructure/
│           │   │   └── interfaces/
│           │   └── resources/
│           │       ├── application.yml
│           │       └── db/migration/
│           └── test/
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

## Como executar

### 1. Pré-requisitos

- JDK 21
- Git
- Docker Engine ou Docker Desktop com Docker Compose v2
- IntelliJ IDEA (opcional)
- Postman, Insomnia ou cURL (para testar a API)

O Maven Wrapper permite executar o projeto sem instalar Maven globalmente. Na primeira execução, pode ser necessário acesso à internet para baixar as dependências.

### 2. Clonar o repositório

Substitua `SEU_USUARIO` pelo usuário ou organização responsável pelo repositório no GitHub.

```bash
git clone https://github.com/alex-dev2015/digital-bank.git
cd digital-bank
```

### 3. Configurar as variáveis de ambiente

Na raiz do repositório:

```bash
cp .env.example .env
```

Configure o arquivo `.env`:

```dotenv
CUSTOMER_DB_USER=digitalbank
CUSTOMER_DB_PASSWORD=change_me
```

Substitua `change_me` por uma senha local de sua escolha. Não versione o `.env` nem credenciais reais. O Docker Compose lê o `.env` automaticamente; a aplicação Java precisa receber essas variáveis separadamente.

### 4. Iniciar o PostgreSQL

Na raiz do repositório:

```bash
docker compose up -d customer-db
docker compose ps
```

Aguarde o container ficar saudável (`healthy`). Para consultar os logs:

```bash
docker compose logs -f customer-db
```

| Configuração | Valor padrão |
| --- | --- |
| Host | `localhost` |
| Porta externa | `5433` |
| Banco | `customer_db` |
| Usuário | `digitalbank` |
| Senha | Definida no `.env` |

### 5. Iniciar o Customer Service

Em um terminal Bash (Linux/macOS), a partir da raiz do projeto:

```bash
set -a
source .env
set +a

cd services/customer-service
chmod +x mvnw
./mvnw spring-boot:run
```

Use um arquivo `.env` compatível com Bash e coloque valores com caracteres especiais entre aspas apropriadas.

No IntelliJ IDEA, abra `services/customer-service/pom.xml` como projeto Maven, selecione o JDK 21 e configure `CUSTOMER_DB_USER` e `CUSTOMER_DB_PASSWORD` nas variáveis de ambiente da configuração de execução da classe `CustomerServiceApplication`. Execute a aplicação.

O Flyway aplica as migrations automaticamente na inicialização. O Hibernate valida o esquema existente, sem criar ou alterar tabelas automaticamente.

**Endereço da aplicação:** `http://localhost:8081`

> A API deve permanecer em ambiente de desenvolvimento confiável. Não exponha a porta 8081 publicamente enquanto não houver autenticação.

## Como testar a API

### Verificar a saúde do serviço

```bash
curl -i http://localhost:8081/actuator/health
```

Resposta esperada: `HTTP 200 OK`.

```json
{"status":"UP"}
```

### Cadastrar um cliente

| Método | Endpoint | Resultado esperado |
| --- | --- | --- |
| POST | `/api/v1/customers` | `201 Created` |

No Postman ou Insomnia, selecione o método `POST`, informe `http://localhost:8081/api/v1/customers`, configure `Content-Type: application/json` e envie o JSON abaixo no corpo da requisição.

```json
{
  "name": "Joao da Silva",
  "cpf": "529.982.247-25",
  "email": "joao@example.com",
  "birthDate": "1990-05-15"
}
```

Alternativamente, execute:

```bash
curl -i -X POST http://localhost:8081/api/v1/customers \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Joao da Silva",
    "cpf": "529.982.247-25",
    "email": "joao@example.com",
    "birthDate": "1990-05-15"
  }'
```

Exemplo de resposta (`201 Created`):

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "Joao da Silva",
  "email": "joao@example.com",
  "status": "ACTIVE",
  "createdAt": "2026-11-30T17:00:00Z"
}
```

O identificador e o horário de criação serão gerados dinamicamente. O CPF acima é um valor de teste com dígitos verificadores válidos; não utilize dados pessoais reais.

### Cenários de validação

Após o primeiro cadastro bem-sucedido, altere o corpo da requisição conforme os exemplos abaixo. Para isolar cada cenário, utilize CPF e e-mail ainda não cadastrados, exceto quando estiver testando duplicidade.

| Cenário | Alteração no JSON | HTTP esperado |
| --- | --- | --- |
| Cadastro válido | Dados válidos e inéditos | `201 Created` |
| CPF inválido | `"cpf": "11111111111"` | `400 Bad Request` |
| CPF duplicado | CPF existente e outro e-mail válido | `409 Conflict` |
| E-mail duplicado | E-mail existente e outro CPF válido (ex.: `11144477735`) | `409 Conflict` |
| E-mail inválido | `"email": "email-invalido"` | `400 Bad Request` |
| Cliente menor de idade | Data de nascimento inferior a 18 anos atrás | `400 Bad Request` |
| Nome ausente | `"name": ""` | `400 Bad Request` |
| Nascimento futuro | `"birthDate": "2099-01-01"` | `400 Bad Request` |

Reenviar o JSON do primeiro cadastro deve resultar em `409 Conflict`, desde que o primeiro registro tenha sido persistido.

Exemplo de resposta de erro no formato Problem Details (campos adicionais podem variar):

```json
{
  "type": "about:blank",
  "title": "Conflict",
  "status": 409,
  "detail": "Customer already registered",
  "instance": "/api/v1/customers"
}
```

### Consultar a persistência no banco

Na raiz do projeto, usando o usuário padrão:

```bash
docker compose exec customer-db psql -U digitalbank -d customer_db \
  -c "SELECT id, name, status, created_at FROM customers;"
```

Se tiver alterado o usuário do banco, substitua `digitalbank` pelo valor configurado. A consulta evita exibir CPF e e-mail desnecessariamente.

## Testes automatizados

A estratégia inicial utiliza JUnit 5 e Mockito para testar o domínio e os casos de uso sem iniciar o Spring ou conectar ao PostgreSQL.

Caso os testes propostos na primeira etapa (`CpfTest` e `CreateCustomerServiceTest`) já estejam adicionados ao repositório, execute a partir de `services/customer-service`:

```bash
./mvnw test -Dtest=CpfTest,CreateCustomerServiceTest
```

Cobertura prevista para esses testes:

- CPF válido, inválido, nulo e formatado;
- igualdade de Value Objects;
- cadastro bem-sucedido;
- rejeição de CPF e e-mail duplicados.

Para executar toda a suíte e verificar o build:

```bash
./mvnw clean verify
```

Mantenha o PostgreSQL ativo e as variáveis de ambiente carregadas caso a suíte inclua o teste de inicialização do contexto Spring gerado pelo Spring Initializr.

Os testes de integração com Testcontainers serão adicionados em uma etapa posterior. Não há percentual de cobertura ou resultado de execução publicado neste momento.

## Solução de problemas

| Problema | Verificação |
| --- | --- |
| `Connection refused` | Confira `docker compose ps`, a porta 5433 e os logs do PostgreSQL. |
| Falha de autenticação no PostgreSQL | Confira se a senha fornecida à aplicação é a mesma usada na inicialização do banco. Alterar o `.env` não altera automaticamente a senha de um banco já inicializado. |
| Variável `CUSTOMER_DB_PASSWORD` não resolvida | Carregue o `.env` no terminal ou configure as variáveis no IntelliJ. |
| `Permission denied` ao executar `mvnw` | Execute `chmod +x mvnw`. |
| Erro relacionado ao Java | Confira `java -version` e `./mvnw -version`; utilize o JDK 21. |
| `409 Conflict` ao repetir o cadastro | Comportamento esperado: CPF ou e-mail já cadastrado. |

### Encerrar o ambiente

Interrompa a aplicação com `Ctrl+C` e, na raiz do repositório, execute:

```bash
docker compose down
```

Os dados do PostgreSQL permanecem no volume Docker. Para reinicializar completamente o banco de desenvolvimento, utilize `docker compose down -v` **somente se desejar apagar todos os dados dos volumes do projeto**.

## Roadmap

| Etapa | Entrega | Status |
| --- | --- | --- |
| 01 | Customer Service — cadastro de clientes | ✅ Concluída |
| 02 | Consulta, atualização, paginação e status de clientes | ⬜ Pendente |
| 03 | Swagger / OpenAPI | ⬜ Pendente |
| 04 | Testes de integração com Testcontainers | ⬜ Pendente |
| 05 | GitHub Actions — CI/CD | ⬜ Pendente |
| 06 | Keycloak e Spring Security | ⬜ Pendente |
| 07 | Account Service — contas bancárias | ⬜ Pendente |
| 08 | Ledger — livro-razão financeiro | ⬜ Pendente |
| 09 | Depósitos e saques simulados | ⬜ Pendente |
| 10 | Transferências e idempotência | ⬜ Pendente |
| 11 | Controle de concorrência | ⬜ Pendente |
| 12 | Kafka e Transactional Outbox | ⬜ Pendente |
| 13 | Notification Service | ⬜ Pendente |
| 14 | Audit Service | ⬜ Pendente |
| 15 | Redis | ⬜ Pendente |
| 16 | Card Service | ⬜ Pendente |
| 17 | API Gateway | ⬜ Pendente |
| 18 | Angular — Internet Banking | ⬜ Pendente |
| 19 | Prometheus e Grafana | ⬜ Pendente |
| 20 | Documentação final e demonstração | ⬜ Pendente |

## Histórico de evolução

### Etapa 01 — Cadastro de clientes

- Implementação do primeiro microsserviço com Java e Spring Boot.
- Organização em camadas seguindo DDD e Arquitetura Hexagonal.
- Cadastro de clientes com validação de CPF, e-mail e regras de negócio.
- Integração com PostgreSQL, migrations Flyway e infraestrutura Docker.
- Disponibilização do endpoint REST de cadastro.

**Próxima entrega:** consulta de clientes por ID, listagem paginada, atualização cadastral e gerenciamento de status.

---

Desenvolvido por **Alex Nascimento de Sousa** — projeto de portfólio e evolução contínua em engenharia de software.

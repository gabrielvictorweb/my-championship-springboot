# 🏆 My Championship Spring Boot (Em Desenvolvimento)

Sistema de gerenciamento de campeonatos desenvolvido com Spring Boot, seguindo os princípios de Clean Architecture e SOLID.

## 📋 Sobre o Projeto

O **My Championship Spring Boot** é uma aplicação REST API para gerenciamento de campeonatos esportivos, permitindo operações de criação, consulta, atualização e exclusão de informações sobre campeonatos.

## 🏗️ Arquitetura

O projeto segue os princípios da **Clean Architecture** (Arquitetura Limpa), organizando o código em camadas bem definidas com responsabilidades claras e baixo acoplamento.

### Camadas da Aplicação

```
┌─────────────────────────────────────────┐
│          Infra Layer                    │
│  (Controllers, Repository, Factories)   │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│       Application Layer                 │
│    (Use Cases, Gateways/Interfaces)     │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│          Domain Layer                   │
│      (Entities, Business Rules)         │
└─────────────────────────────────────────┘
```

#### 1️⃣ **Domain (Domínio)**

- **Localização**: `domain/entity/`
- **Responsabilidade**: Contém as entidades de negócio e regras de domínio
- **Exemplo**: `Championship.java` - Representa a entidade principal do sistema
- **Características**:
    - Não depende de nenhuma outra camada
    - Contém apenas lógica de negócio pura
    - Independente de frameworks

#### 2️⃣ **Application (Aplicação)**

- **Localização**: `application/usecase/` e `application/gateway/`
- **Responsabilidade**: Orquestra o fluxo de dados e contém os casos de uso
- **Componentes**:
    - **Use Cases**: `GetAllChampionships.java` - Lógica de aplicação específica
    - **Gateways**: `ChampionshipGateway.java` - Interface que define contratos para acesso a dados
- **Características**:
    - Define as regras de aplicação
    - Coordena o fluxo entre domain e infra
    - Não conhece detalhes de implementação

#### 3️⃣ **Infrastructure (Infraestrutura)**

- **Localização**: `infra/controller/`, `infra/repository/`, `infra/presenter/`, `infra/factory/`
- **Responsabilidade**: Implementações técnicas e integrações externas
- **Componentes**:
    - **Controllers**: Recebem requisições HTTP e delegam aos use cases
    - **Repository**: Implementa os gateways com acesso ao banco de dados
    - **Presenters**: Convertem entidades de domínio em DTOs para resposta
    - **Factories**: Gerenciam a criação e injeção de dependências dos use cases
- **Características**:
    - Contém detalhes de implementação
    - Adaptadores para frameworks externos
    - Facilmente substituível

## ⚡ Princípios SOLID Aplicados

### **S** - Single Responsibility Principle (Princípio da Responsabilidade Única)

Cada classe tem uma única razão para mudar:

- `GetAllChampionships`: Responsável apenas por buscar todos os campeonatos
- `ChampionshipPresenter`: Responsável apenas por converter entidades em respostas
- `GetAllChampionshipsController`: Responsável apenas por receber requisições HTTP

### **O** - Open/Closed Principle (Princípio Aberto/Fechado)

As classes estão abertas para extensão, mas fechadas para modificação:

- `ChampionshipGateway` é uma interface que pode ter múltiplas implementações sem modificar o use case
- Novos use cases podem ser adicionados sem modificar os existentes

### **L** - Liskov Substitution Principle (Princípio da Substituição de Liskov)

As implementações podem ser substituídas por suas abstrações:

- `ChampionshipRepository` implementa `ChampionshipGateway` e pode ser substituído por qualquer outra implementação
- O use case depende da interface, não da implementação concreta

### **I** - Interface Segregation Principle (Princípio da Segregação de Interface)

Interfaces específicas ao invés de interfaces genéricas:

- `ChampionshipGateway` define apenas os métodos necessários para o domínio de campeonatos
- Controllers implementam apenas os endpoints necessários

### **D** - Dependency Inversion Principle (Princípio da Inversão de Dependência)

Dependa de abstrações, não de implementações concretas:

- `GetAllChampionships` depende de `ChampionshipGateway` (abstração), não de `ChampionshipRepository` (implementação)
- A injeção de dependências é feita através das factories
- As camadas internas não conhecem as camadas externas

## 🛠️ Tecnologias Utilizadas

- **Java 21** - Linguagem de programação
- **Spring Boot 4.0.2** - Framework principal
- **Spring Data JPA** - Persistência de dados
- **PostgreSQL** - Banco de dados relacional
- **Flyway** - Controle de versão do banco de dados
- **Docker & Docker Compose** - Containerização
- **Maven** - Gerenciamento de dependências
- **Swagger/OpenAPI** - Documentação da API

## 📦 Estrutura de Pacotes

```
src/main/java/com/example/mychampionshipspringboot/
│
├── domain/                           # Camada de Domínio
│   └── entity/                       # Entidades de negócio
│       └── Championship.java
│
├── application/                      # Camada de Aplicação
│   ├── gateway/                      # Interfaces/Contratos
│   │   └── ChampionshipGateway.java
│   └── usecase/                      # Casos de uso
│       └── GetAllChampionships.java
│
├── infra/                            # Camada de Infraestrutura
│   ├── controller/                   # Controllers REST
│   │   └── GetAllChampionshipsController.java
│   ├── repository/                   # Implementações de acesso a dados
│   │   └── ChampionshipRepository.java
│   ├── presenter/                    # Conversores de resposta
│   │   └── ChampionshipPresenter.java
│   └── factory/                      # Factories de injeção de dependência
│       └── GetAllChampionshipsFactory.java
│
└── MyChampionshipSpringbootApplication.java  # Classe principal
```

## 🚀 Como Executar a Aplicação

### Pré-requisitos

- Java 21 ou superior
- Docker e Docker Compose
- Maven 3.6+ (ou usar o wrapper incluído `./mvnw`)

### Passo 1: Clonar o Repositório

```bash
git clone <seu-repositorio>
cd my-championship-springboot
```

### Passo 2: Subir o Banco de Dados

Inicie o PostgreSQL usando Docker Compose:

```bash
docker-compose up -d
```

Isso irá:

- Criar um container PostgreSQL na porta 5432
- Configurar o banco de dados `postgres`
- Usar as credenciais: usuário `postgres` / senha `123456`

### Passo 3: Compilar o Projeto

```bash
./mvnw clean install
```

Ou no Windows:

```bash
mvnw.cmd clean install
```

### Passo 4: Executar a Aplicação

```bash
./mvnw spring-boot:run
```

Ou no Windows:

```bash
mvnw.cmd spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

### Passo 5: Acessar a Documentação da API

Acesse a documentação Swagger em:

```
http://localhost:8080/swagger-ui.html
```

## 📡 Endpoints da API

### Listar Todos os Campeonatos

```http
GET /championships
```

**Resposta (200 OK):**

```json
[
    {
        "id": 1,
        "name": "Brasileirao",
        "season": "2024",
        "startDate": "2024-04-01",
        "endDate": "2024-12-01"
    }
]
```

## 🗄️ Banco de Dados

### Configuração

As configurações do banco estão em `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=123456

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Migrations

O projeto utiliza Flyway para versionamento do banco de dados. As migrations são executadas automaticamente ao iniciar a aplicação.

## 🧪 Testes

Para executar os testes:

```bash
./mvnw test
```

## 🎯 Benefícios da Arquitetura

### ✅ Testabilidade

- Casos de uso podem ser testados independentemente da infraestrutura
- Fácil criação de mocks e stubs das interfaces

### ✅ Manutenibilidade

- Separação clara de responsabilidades
- Mudanças em uma camada não afetam as outras

### ✅ Escalabilidade

- Fácil adicionar novos casos de uso
- Simples substituir implementações (ex: mudar de PostgreSQL para MongoDB)

### ✅ Independência de Frameworks

- A lógica de negócio não depende do Spring
- Possível migrar para outro framework mantendo o core

### ✅ Regras de Negócio Protegidas

- O domínio é isolado e protegido de mudanças externas
- Facilita a evolução das regras de negócio

## 📝 Boas Práticas Implementadas

- ✨ Clean Architecture
- ✨ Princípios SOLID
- ✨ Injeção de Dependências
- ✨ Separation of Concerns
- ✨ Interface Segregation
- ✨ Dependency Inversion
- ✨ Documentação com Swagger/OpenAPI
- ✨ Versionamento de banco com Flyway
- ✨ Containerização com Docker

## 🔄 Fluxo de uma Requisição

```
1. HTTP Request → Controller (Infra)
2. Controller → Use Case (Application)
3. Use Case → Gateway Interface (Application)
4. Gateway Interface ← Repository Implementation (Infra)
5. Repository → Database
6. Database → Repository
7. Repository → Use Case (retorna Entity)
8. Use Case → Controller
9. Controller → Presenter (converte para DTO)
10. Presenter → Controller
11. Controller → HTTP Response
```

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para abrir issues e pull requests.

## 📄 Licença

Este projeto é open source e está disponível sob a licença MIT.

---

Desenvolvido com ☕ e Spring Boot

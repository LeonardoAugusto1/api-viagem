# API Viagem ✈️

API REST desenvolvida com **Java e Spring Boot** para gerenciamento de viagens, viajantes e reservas.

**Status:** Em desenvolvimento 🚧

## Tecnologias utilizadas

- Java 25
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Docker e Docker Compose
- JUnit 5
- Mockito
- Git e GitHub

## Funcionalidades

### Viagens
- Cadastro de viagens.
- Listagem de viagens.
- Busca de viagem por ID.
- Atualização de viagens.
- Encerramento de viagens.
- Cancelamento de viagens.

### Viajantes
- Cadastro de viajantes.
- Listagem de viajantes.
- Busca de viajante por ID.
- Atualização de dados.
- Desativação e reativação de viajantes.

### Reservas
- Gerenciamento de reservas.
- Controle de vagas disponíveis.
- Fila de espera.
- Cancelamento de reservas.
- Promoção automática de reservas da fila de espera quando uma vaga é liberada.

## Estrutura do projeto

O projeto utiliza uma arquitetura em camadas, separando as responsabilidades:

- `controller`: recebe e gerencia as requisições HTTP.
- `service`: concentra as regras de negócio.
- `repository`: responsável pelo acesso ao banco de dados.
- `model`: contém as entidades do sistema.
- `exception`: tratamento e gerenciamento de exceções.
- `utils`: contém enums e classes auxiliares.

## Banco de dados

O projeto utiliza **MySQL** para persistência dos dados, com o auxílio do Spring Data JPA.

O ambiente de desenvolvimento conta com Docker e Docker Compose para facilitar a configuração do banco de dados.

## Testes automatizados

O projeto utiliza JUnit 5 e Mockito para a criação de testes automatizados.

Atualmente, estão sendo desenvolvidos testes unitários para validar as regras de negócio dos Services, utilizando mocks para simular as dependências e evitar o acesso direto ao banco de dados durante esses testes.

- Testes unitários do `ViagemService`.
- Validação de cenários de sucesso.
- Validação de exceções e regras de negócio.
- Verificação das interações com os repositories.

## Objetivo

Projeto desenvolvido para praticar e aprofundar conhecimentos em desenvolvimento Back-End com Java e Spring Boot, aplicando conceitos de APIs REST, persistência de dados, relacionamentos entre entidades, regras de negócio, testes automatizados e containerização.

## Autor

**Leonardo Augusto**

[GitHub](https://github.com/LeonardoAugusto1)

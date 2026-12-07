# API Viagem ✈️

API REST desenvolvida com Java e Spring Boot para gerenciamento de viagens, viajantes e reservas.

**Status:** Em desenvolvimento 🚧

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Docker e Docker Compose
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

*As funcionalidades estão sendo desenvolvidas gradualmente.*

## Estrutura do projeto

O projeto está organizado em camadas:

- `controller`: recebe e gerencia as requisições HTTP.
- `service`: concentra as regras de negócio.
- `repository`: responsável pelo acesso ao banco de dados.
- `model`: contém as entidades do sistema.
- `exception`: tratamento de exceções.
- `utils`: enums e classes auxiliares.

## Banco de dados

O projeto utiliza MySQL com Spring Data JPA para persistência dos dados.

O ambiente de desenvolvimento conta com Docker e Docker Compose para configuração do banco de dados.

## Objetivo

Projeto desenvolvido para praticar e aprofundar conhecimentos em desenvolvimento Back-End com Java e Spring Boot, aplicando conceitos de APIs REST, persistência de dados, relacionamentos entre entidades, regras de negócio e containerização.

## Autor

Leonardo Augusto

[GitHub](https://github.com/LeonardoAugusto1)
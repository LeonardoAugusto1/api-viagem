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
- MockMvc
- Git e GitHub

## Funcionalidades

### Viagens
- Cadastro de viagens.
- Listagem de viagens.
- Busca de viagem por ID.
- Atualização de viagens.
- Encerramento de viagens.
- Cancelamento de viagens.
- Validação de capacidade, preço e datas.

### Viajantes
- Cadastro de viajantes.
- Listagem de viajantes.
- Busca de viajante por ID.
- Atualização de dados.
- Desativação e reativação de viajantes.

### Reservas
- Cadastro e gerenciamento de reservas.
- Controle de vagas disponíveis.
- Fila de espera automática quando uma viagem está lotada.
- Cancelamento de reservas.
- Promoção automática da próxima reserva da fila de espera quando uma vaga é liberada.
- Validação de reservas duplicadas e viajantes inativos.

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

O ambiente de desenvolvimento utiliza Docker e Docker Compose para facilitar a configuração e execução do banco de dados.

## Testes automatizados

O projeto utiliza **JUnit 5, Mockito e MockMvc** para validar as regras de negócio, os endpoints HTTP e o tratamento de exceções.

Atualmente, a suíte possui **54 testes automatizados aprovados**, distribuídos entre:

| Classe de teste | Testes |
|---|---:|
| ViagemServiceTest | 17 |
| ViajanteServiceTest | 7 |
| ReservaServiceTest | 11 |
| ReservaControllerTest | 2 |
| ViagemControllerTest | 6 |
| ViajanteControllerTest | 6 |
| GlobalExceptionHandlerTest | 4 |
| ApiViagemApplicationTests | 1 |
| **Total** | **54** |

Os testes contemplam:

- Validação das regras de negócio.
- Cenários de sucesso e exceções.
- Verificação das interações com os repositories.
- Testes dos endpoints HTTP.
- Validação dos códigos de resposta HTTP.
- Tratamento global de exceções.
- Carregamento do contexto completo da aplicação.

**Resultado da execução conjunta:**

```text
Tests run: 54, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

Para executar todos os testes pelo Maven:

```bash
./mvnw test
```

No Windows PowerShell:

```powershell
.\mvnw.cmd test
```

O teste de contexto completo da aplicação requer que o MySQL esteja disponível e configurado corretamente.

## Objetivo

Projeto desenvolvido para praticar e aprofundar conhecimentos em desenvolvimento Back-End com Java e Spring Boot, aplicando conceitos de APIs REST, persistência de dados, relacionamentos entre entidades, regras de negócio, testes automatizados e containerização.

## Autor

**Leonardo Augusto**

[GitHub](https://github.com/LeonardoAugusto1)
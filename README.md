# Controle de Vagas

API REST desenvolvida em Java com Spring Boot para controle de candidaturas de estágio e emprego.  
O sistema permite cadastrar, listar, atualizar e excluir vagas, persistindo os dados em um banco PostgreSQL.

Este projeto foi desenvolvido com foco em aprendizado prático de backend, seguindo boas práticas de arquitetura REST e organização em camadas.

## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman
- Git & GitHub

## Conceitos Aplicados

- Arquitetura em camadas:
  - Controller (exposição da API)
  - Service (regras de negócio)
  - Repository (acesso ao banco de dados)
- CRUD completo (Create, Read, Update, Delete)
- Persistência com JPA/Hibernate
- Tratamento correto de erros REST (HTTP 404)
- Injeção de dependência com Spring
- Versionamento de código com Git

## Estrutura do Projeto

```text
src/main/java/com/joao/controlevagas
│
├── controller
│   └── VagaController.java
│
├── model
│   └── Vaga.java
│
├── repository
│   └── VagaRepository.java
│
├── service
│   └── VagaService.java
│
└── ControleVagasApplication.java
```
Funcionalidades:

-Criar uma nova vaga

-Listar todas as vagas

-Buscar vaga por ID

-Atualizar vaga existente

-Deletar vaga

Retorno de erro 404 para recursos inexistentes

Endpoints da API
Criar vaga
POST /vagas
Body (JSON):
```
{
  "empresa": "Google",
  "cargo": "Estágio Backend Java",
  "observacoes": "Aplicação via LinkedIn"
}
```
Listar todas as vagas
GET /vagas

Buscar vaga por ID
GET /vagas/{id}

Atualizar vaga
PUT /vagas/{id}

Body (JSON):
```
{
  "empresa": "Google",
  "cargo": "Estágio Backend Java",
  "status": "Entrevista Técnica",
  "observacoes": "Contato por e-mail"
}
```
Deletar vaga
DELETE /vagas/{id}

Banco de Dados
PostgreSQL
As tabelas são geradas automaticamente pelo Hibernate
Configuração realizada no arquivo application.properties
Exemplo de configuração:

properties
spring.datasource.url=jdbc:postgresql://localhost:5432/controle_vagas
spring.datasource.username=postgres
spring.datasource.password=******
spring.jpa.hibernate.ddl-auto=update

Testes
Os endpoints foram testados manualmente utilizando o Postman, incluindo:
Criação de vagas
Listagem
Busca por ID
Atualização
Exclusão
Verificação de erro 404 para recursos inexistentes

Como Executar o Projeto
Clone o repositório:
git clone https://github.com/joboueke/controle-vagas.git

Configure o banco PostgreSQL
Execute a aplicação pela classe:
ControleVagasApplication.java

A API estará disponível em:
http://localhost:8080



\# 🚚 API de Entregas



&#x20;  Projeto desenvolvido para estudos de Java, Spring Boot, PostgreSQL, Docker e desenvolvimento de APIs REST.



\## 🎯 Objetivo



&#x20;  Criar uma API para gerenciamento de clientes, endereços e entregas, aplicando conceitos de desenvolvimento backend e banco de dados.



\## 🛠️ Tecnologias Utilizadas

&#x20; 

&#x20; - Java

&#x20; - Spring Boot

&#x20; - Maven

&#x20; - PostgreSQL

- 🔗 Spring Data JPA / Hibernate

&#x20; - Docker

&#x20; - Postman

&#x20; - Git e GitHub



\## ⚙️ Funcionalidades Implementadas

&#x20;  

&#x20;### 👥 Clientes

&#x20; 

&#x20; - Cadastro de clientes

&#x20; - Consulta de clientes

&#x20; - Consulta por CPF

&#x20; - Atualização de clientes 

&#x20; - Inativação lógica (Soft Delete)

&#x20; - Consulta de clientes ativos



\### 🏠 Endereços

&#x20; 

&#x20; - Cadastro de endereços

&#x20; - Consulta de endereços

&#x20; - Atualização de endereços



\##  📂 Estrutura do Projeto



&#x20; - Controller

&#x20; - Service

&#x20; - Repository

&#x20; - Entity



\## 🔗 Endpoints Principais

&#x20;

\### 👥 Clientes



&#x20; ```http

&#x20; GET /clientes

&#x20; GET /clientes/ativos

&#x20; GET /clientes/cpf/{cpf}

&#x20; POST /clientes

&#x20; PUT /clientes/{id}

&#x20; DELETE /clientes/{id}

&#x20; ```



\## 🗄️ Banco de Dados

&#x20; 

&#x20;  O projeto utiliza PostgreSQL executando em container Docker



\## 🚀 Como Executar

&#x20; 

&#x20; 1. Clonar o projeto

&#x20; 2. Configurar o PostgreSQL

&#x20; 3. Ajustar o arquivo `application.properties`

&#x20; 4. Executar a aplicação Spring Boot



\## 🚀 Status do Projeto



&#x20;🚧 Em desenvolvimento



\## 📌 Próximas Implementações

&#x20;

&#x20; - Relacionamento Cliente <-> Endereço

&#x20; - Cadastro de Entregas 

&#x20; - Validações

&#x20; - Tratamento de exceções

&#x20; - Testes automatizados

&#x20; - Documentação da API



\## 👩‍💻 Autora

&#x20;

&#x20;🌷 Jane Márcia 🌷



&#x20; 

## 🔗 Relacionamentos 

A aplicação possui relacionamento entre entidades utilizando JPA/Hibernate:

### Cliente -> Endereço

Um cliente pode possuir um ou mais endereços cadastrados.

Exemplo de retorno da API:

```json
{
      "idCliente": 6,
      "nomeCompleto": "Igor Omarov",
      "enderecos": [
         {
             "idEndereco": 7,
             "cidade": "Tiradentes",
             "estado": "MG"
         }
      ]
}


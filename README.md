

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

       - Relacionamento com clientes
       



\##  📂 Estrutura do Projeto



&#x20; - Controller

&#x20; - Service

&#x20; - Repository

&#x20; - Entity



\## 🔗 Endpoints Principais

&#x20;

\### 👥 Clientes



    ```http

     GET /clientes

     GET /clientes/ativos
 
     GET /clientes/cpf/{cpf}

    POST /clientes

    PUT /clientes/{id}

    DELETE /clientes/{id}

    ```

### 🏠Endereços

     ``` http

     GET /enderecos
     
     GET /enderecos/{id}
     
     POST /enderecos
     
     PUT /enderecos/{id}
     
     DELETE /enderecos/{id}

     ```
     

    
##  🧪 Testes da API 

Os testes dos endpoints foram realizados utilizando o Postman.

Foram validados: 

- Cadastro de clientes
- Cadastro de endereços
- Consulta de clientes
- Consulta de endereços
- Relacionamento entre Cliente e Endereço
- Atualização de registros
- Inativação lógica (Soft Delete)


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

Foi implementado o relacionamento  entre Cliente e Endereço utilizando:
- `@OneToMany` na entidade Cliente
- `@ManyToOne` na entidade Endereço

Um cliente pode possuir um ou mais endereços cadastrados.

Para tratar a serialização do relacionamento bidirecional foram utilizados:

- `@JsonManagedReference`
- `@JsonBackReference`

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
    ```

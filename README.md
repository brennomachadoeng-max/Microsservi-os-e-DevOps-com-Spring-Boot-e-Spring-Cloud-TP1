# Sistema de Organização de Pedidos para Entregas Mercado

**Instituto Infnet**  
**Aluno:** Brenno A. P. Machado  
**Disciplina:** Microsserviços e DevOps com Spring Boot e Spring Cloud [26E3_3]  
**Projeto:** Teste de Performance 1 (TP1)  
**Local e Data:** Feira de Santana-BA, 2026  
**Repositório GitHub:** [Microsservi-os-e-DevOps-com-Spring-Boot-e-Spring-Cloud-TP1](https://github.com/brennomachadoeng-max/Microsservi-os-e-DevOps-com-Spring-Boot-e-Spring-Cloud-TP1)

---

## 📝 Descrição do Projeto

O projeto foi desenvolvido para resolver problemas operacionais em um mercado que passou a receber pedidos via WhatsApp. O fluxo manual gerava dificuldades na identificação de itens já separados vs. pendentes e transtornos na localização de endereços por novos entregadores.

A solução consiste em uma arquitetura de microsserviços que permite gerenciar o cadastro de clientes, controle de itens dos pedidos, separação de mercadorias, rotas de entrega via Google Maps e acompanhamento dos status dos pedidos (em separação, a caminho, entregue ou cancelado).

### Por que Microsserviços?
A arquitetura baseada em microsserviços foi adotada para separar as responsabilidades do domínio do negócio de forma clara e independente:
* **Domínio de Clientes:** Focado no gerenciamento de dados de usuários e endereços.
* **Domínio de Pedidos:** Focado no gerenciamento da dinâmica de itens, estoque/compras e ciclo de vida das entregas.

Essa divisão melhora a organização, facilita a manutenção contínua e permite o escalamento independente de cada módulo.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 21+
* **Framework:** Spring Boot
* **Spring Cloud Components:**
  * **Spring Cloud Eureka:** Service Discovery Server.
  * **Spring Cloud OpenFeign:** Comunicação declarativa via HTTP/REST entre os microsserviços.
  * **API Gateway:** Ponto único de entrada (Roteador/Proxy) para as requisições externas.
* **Banco de Dados:** MongoDB (MongoDB Atlas)
  * *Justificativa:* O MongoDB foi escolhido para o microsserviço de pedidos por sua estrutura flexível baseada em documentos JSON/BSON, que se adapta facilmente às constantes mudanças nos atributos de produtos e pedidos sem a necessidade de migrações complexas de banco de dados, além de oferecer altíssima performance de leitura/escrita e integração nativa com o Spring Data MongoDB.
* **Gerenciador de Dependências:** Maven

---

## 🧩 Lista dos Serviços e Portas Utilizadas

| Serviço | Descrição | Porta Padrão |
| :--- | :--- | :---: |
| **Server** | Servidor de registro e localização de serviços (Eureka Server) | `8088` |
| **API Gateway** | Roteador principal e ponto de integração da aplicação | `8084` |
| **Clientes Service** | Microsserviço responsável pela gestão de clientes e seus endereços | `8083`|
| **Pedidos Service** | Microsserviço responsável pela gestão de pedidos e itens do pedido | `8082`|

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* Java JDK 21+ instalado.
* Maven instalado.
* Conexão com a internet (para acesso ao MongoDB Atlas).

### Ordem de Inicialização

1. **Inicie o Discovery Server (Eureka):**
   * Navegue até o módulo do Discovery Server e execute:
     ```bash
     mvn spring-boot:run
     ```
2. **Inicie os Microsserviços de Negócio (Clientes e Pedidos):**
   * No diretório de cada microsserviço, execute:
     ```bash
     mvn spring-boot:run
     ```
3. **Inicie o API Gateway:**
   * Navegue até o módulo do API Gateway e execute:
     ```bash
     mvn spring-boot:run
     ```

---

## 🔍 Como Acessar o Discovery Server

Após inicializar o serviço do Discovery Server na porta `8088`, abra o navegador e acesse:

* **URL:** `http://localhost:8088`

No painel do Eureka, você verá os serviços `CLIENTES`, `PEDIDOS` e `GATEWAY` devidamente registrados e ativos
---

## 🌐 Como Testar as Rotas pelo API Gateway

Todas as requisições externas devem ser direcionadas exclusivamente para a porta do **API Gateway (`8084`)**. O Gateway encaminhará as chamadas automaticamente para os microsserviços correspondentes.

### Endpoints Disponíveis

#### 👤 Clientes Service

##### Entidade: Cliente
* **Cadastrar Cliente:**
  `POST http://localhost:8084/clientes`
* **Listar Clientes:**
  `GET http://localhost:8084/clientes`
* **Buscar Cliente por ID:**
  `GET http://localhost:8084/clientes/{id}`
* **Atualizar Cliente:**
  `PUT http://localhost:8084/clientes/{id}`

##### Entidade: Endereço
* **Cadastrar Endereço:**
  `POST http://localhost:8084/enderecos`
* **Listar Endereços:**
  `GET http://localhost:8084/enderecos`
* **Buscar Endereço por ID:**
  `GET http://localhost:8084/enderecos/{id}`
* **Atualizar Endereço:**
  `PUT http://localhost:8084/enderecos/{id}`

---

#### 📦 Pedidos Service

##### Entidade: Pedido
* **Criar Pedido:**
  `POST http://localhost:8084/pedidos`
* **Listar Pedidos:**
  `GET http://localhost:8084/pedidos`
* **Buscar Pedido por ID:**
  `GET http://localhost:8084/pedidos/{id}`
* **Marcar Pedido A Caminho:**
  `PUT http://localhost:8084/pedidos/pedidoACaminho/{id}`
* **Marcar Pedido como Entregue:**
  `PUT http://localhost:8084/pedidoEntregue/{id}`
* **Marcar Pedido Cancelado:**
  `PUT http://localhost:8084/pedidos/pedidoCancelado/{id}`

##### Entidade: Item do Pedido
* **Cadastrar Item do Pedido:**
  `POST http://localhost:8084/itens-pedido`
* **Listar Itens de Pedido:**
  `GET http://localhost:8084/itens-pedido`
* **Buscar Item por ID:**
  `GET http://localhost:8084/itens-pedido/{id}`
* **Atualizar Item:**
  `PUT http://localhost:8084/itens-pedido/{id}`
* **Alternar Status Separação de Item:**
  `PATCH http://localhost:8084/itens-pedido/{id}/separado`
* **Alternar Status Item para Compra:**
  `PATCH http://localhost:8084/itens-pedido/{id}/item-para-compra`
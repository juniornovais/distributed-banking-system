#  Distributed Banking System

Um sistema bancário distribuído desenvolvido com **Spring Boot** que demonstra conceitos avançados de arquitetura distribuída, processamento assíncrono e integração com múltiplas tecnologias.

##  Visão Geral

Este projeto implementa um sistema de transferências bancárias com foco em:
-  **Escalabilidade**: Arquitetura distribuída com message broker
-  **Resiliência**: Processamento assíncrono e cache distribuído
-  **Performance**: Redis para cache e MongoDB para auditoria
-  **Conformidade**: Transações seguras com validações

### Arquitetura de Alto Nível

```
┌─────────────────────────────────────────────────────────────┐
│                    Cliente REST API                         │
└────────────────────────────┬────────────────────────────────┘
                             │
                    POST /transferencias
                             │
        ┌────────────────────▼────────────────────┐
        │    TransferenciaController (REST)       │
        └────────────────────┬────────────────────┘
                             │
              ┌──────────────▼──────────────┐
              │      RabbitMQ (Fila)        │
              │   Message Broker            │
              └──────────────┬──────────────┘
                             │
        ┌────────────────────▼────────────────────┐
        │   TransferenciaWorker (Consumer)        │
        │   - Debita conta origem                 │
        │   - Credita conta destino               │
        │   - Registra auditoria                  │
        └────────────┬───────────┬────────────────┘
                     │           │
        ┌────────────▼──┐  ┌─────▼──────────────┐
        │  PostgreSQL   │  │   MongoDB + Redis  │
        │  (Dados)      │  │   (Auditoria)      │
        └───────────────┘  └────────────────────┘
```

---

##  Tecnologias Utilizadas

| Tecnologia | Versão | Função |
|---|---|---|
| **Java** | 17 | Linguagem de programação |
| **Spring Boot** | 3.2.5 | Framework web e DI |
| **PostgreSQL** | Latest | Banco de dados relacional |
| **MongoDB** | Latest | Armazenamento de logs/auditoria |
| **Redis** | Latest | Cache distribuído |
| **RabbitMQ** | Latest | Message broker (filas) |
| **Docker** | - | Containerização |

---

## 🛠️ Pré-requisitos

Você precisa ter instalado:

- **Java 17+**
  ```bash
  java -version
  ```

- **Maven 3.8+**
  ```bash
  mvn -version
  ```

- **Docker & Docker Compose** (para infra local)
  ```bash
  docker --version
  docker-compose --version
  ```

---

## 🚀 Como Configurar e Executar

### 1️⃣ **Opção A: Com Docker Compose (Recomendado)**

Clone o repositório:
```bash
cd distributed-banking-system
```

Inicie todos os serviços:
```bash
docker-compose up -d
```

Aguarde o boot (30-60 segundos) e a aplicação estará pronta em:
- **API REST**: http://localhost:8080
- **MongoDB**: http://localhost:27017
- **Redis**: http://localhost:6379
- **RabbitMQ Management**: http://localhost:15672 (guest/guest)

### 2️⃣ **Opção B: Local (Sem Docker)**

Certifique-se de que PostgreSQL, MongoDB, Redis e RabbitMQ estão rodando localmente.

Então execute:
```bash
# Build do projeto
mvn clean install

# Executar aplicação
mvn spring-boot:run
```

A aplicação estará disponível em: **http://localhost:8080**


---

## 🔄 Fluxo de Transferência

```
1. Cliente envia requisição POST /transferencias
   ↓
2. TransferenciaController valida e envia para RabbitMQ
   ↓
3. TransferenciaWorker consome a mensagem
   ↓
4. Busca contas no PostgreSQL (com cache Redis)
   ↓
5. Valida saldo e debita conta origem
   ↓
6. Credita conta destino
   ↓
7. Registra auditoria no MongoDB
   ↓
8. Commit das transações
```



## 📚 Conceitos Aprendidos

Este projeto demonstra:

| Conceito | Implementação |
|---|---|
| **Arquitetura Distribuída** | RabbitMQ + Microserviços |
| **Processamento Assíncrono** | Worker + Message Broker |
| **Cache Distribuído** | Redis |
| **Persistência em Camadas** | PostgreSQL + MongoDB |
| **REST API** | Spring Web MVC |
| **Segurança de Transação** | ACID + Validações |
| **Auditoria** | MongoDB + Logs estruturados |
| **Docker** | Containerização e Orquestração |

---

## 📝 Licença

Este projeto está sob licença **MIT**. Veja [LICENSE](LICENSE) para detalhes.




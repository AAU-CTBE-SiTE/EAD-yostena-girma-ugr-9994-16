# Lab 10 — Urica Eureka, API Gateway, Config, and Ollama

Spring Boot 4.2 / Spring Cloud 2026.0 multi-module lab: Git-backed configuration, Eureka service discovery, an API Gateway entry point, an order dataset service, and an AI Q&A service powered by Ollama.

## Architecture

| Module | Port | Role |
|--------|------|------|
| `config-server` | 8888 | Serves `.yml` configs from `config-repo` via Git |
| `eureka-server` | 8761 | Service discovery |
| `api-service` | 8080 | API Gateway (`spring-cloud-starter-gateway-server-webflux`) |
| `order-service` | 8081 | One H2 database and one order dataset |
| `ai-service` | 8082 | AI Q&A with Ollama |

Clients call only the gateway. Services register with Eureka. Shared and sensitive properties are pulled from the config server.

## Prerequisites

- Java 21
- Maven Wrapper (`mvnw` / `mvnw.cmd`)
- [Ollama](https://ollama.com) with model `llama3.2`:

```bash
ollama pull llama3.2
```

## Startup order

From the repository root (separate terminals):

```bash
./mvnw -pl config-server spring-boot:run
./mvnw -pl eureka-server spring-boot:run
./mvnw -pl order-service spring-boot:run
./mvnw -pl ai-service spring-boot:run
./mvnw -pl api-service spring-boot:run
```

On Windows use `mvnw.cmd` instead of `./mvnw`.

## Dataset

`order-service` owns a single H2 database and seed data, including:

- Customer **101** with **2** orders
- Customer **102** ordered **Samsung 29**

## Example calls (gateway only)

How many orders does customer 101 have:

```bash
curl "http://localhost:8080/orders/count?customerId=101"
curl -X POST http://localhost:8080/ai/ask -H "Content-Type: application/json" -d "{\"question\":\"How many orders does customer 101 order?\"}"
```

Who orders what:

```bash
curl http://localhost:8080/orders/who
curl -X POST http://localhost:8080/ai/ask -H "Content-Type: application/json" -d "{\"question\":\"Who orders what?\"}"
```

## Config in Git

YAML under `config-repo/` (gateway routes, datasource credentials, Ollama settings) is managed in Git and served by `config-server`. On first start the config server initializes a local Git repository in that folder so clients can pull configuration.

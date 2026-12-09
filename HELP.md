# Urica — Eureka, Config, API Gateway, and Ollama

Multi-module Spring Boot 4.2 / Spring Cloud 2026.0 stack for Urica.

## Modules

| Module | Port | Role |
|--------|------|------|
| config-server | 8888 | Pulls `.yml` configs from `config-repo` via Git |
| eureka-server | 8761 | Service discovery |
| api-service | 8080 | API Gateway entry point (`spring-cloud-starter-gateway-server-webflux`) |
| order-service | 8081 | One H2 database and one order dataset |
| ai-service | 8082 | AI Q&A with Ollama |

## Prerequisites

- Java 21
- Maven Wrapper (`mvnw`)
- [Ollama](https://ollama.com) running locally with `llama3.2`:

```bash
ollama pull llama3.2
```

## Startup order

From the repository root:

```bash
./mvnw -pl config-server spring-boot:run
./mvnw -pl eureka-server spring-boot:run
./mvnw -pl order-service spring-boot:run
./mvnw -pl ai-service spring-boot:run
./mvnw -pl api-service spring-boot:run
```

On Windows use `mvnw.cmd` instead of `./mvnw`.

## Example calls (gateway only)

How many orders does customer 101 have:

```bash
curl "http://localhost:8080/orders/count?customerId=101"
curl -X POST http://localhost:8080/ai/ask -H "Content-Type: application/json" -d "{\"question\":\"How many orders does customer 101 order?\"}"
```

Who orders what (includes Customer 102 / Samsung 29):

```bash
curl http://localhost:8080/orders/who
curl -X POST http://localhost:8080/ai/ask -H "Content-Type: application/json" -d "{\"question\":\"Who orders what?\"}"
```

## Config in Git

Sensitive and shared properties live under `config-repo/*.yml` and are served by the config server. On first start the config server initializes a local Git repository in that folder so clients can pull configuration management values.

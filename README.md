# Alunos SENAD — Sistema Full-Stack

Projeto acadêmico full-stack para gerenciamento de alunos, composto por API REST em **Java Spring Boot**, interface web em **Angular** e persistência em **MongoDB**, orquestrados com **Docker Compose**.

## Arquitetura
- **`backend/`**: API REST em Java com Spring Boot e Spring Data MongoDB.
- **`frontend/`**: Aplicação SPA em Angular servida via Nginx com proxy reverso para `/api`.
- **`docker-compose.yml`**: Orquestração dos containers do backend (porta `8080`) e frontend (porta `4200`).

## Como executar com Docker
1. Configure a variável `SPRING_DATA_MONGODB_URI` no arquivo `docker-compose.yml` com sua string de conexão MongoDB.
2. Suba os containers:
```bash
docker compose up --build
```
3. Acesse o frontend em `http://localhost:4200` e a API em `http://localhost:8080`.

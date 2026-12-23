# Replicador de Banco de Dados

Sistema desktop em Java para replicação de tabelas entre bancos de dados PostgreSQL. Permite cadastrar processos de replicação definindo origem, destino, tabelas e filtros, e executar a cópia dos dados de forma ordenada.

---

## Pré-requisitos

- Java 11+
- Docker e Docker Compose

---

## Como rodar

**1. Suba o banco de dados:**
```bash
docker-compose up -d
```

Isso sobe um PostgreSQL na porta `5430` e o Adminer (interface web) na porta `8080`.

**2. Execute o script de criação das tabelas:**

Rode o arquivo `src/script/001.sql` no banco. Há dois modos:

**Interface web (Adminer)** — acesse `http://localhost:8080` com as credenciais:

| Campo    | Valor      |
|----------|------------|
| Sistema  | PostgreSQL |
| Servidor | db         |
| Usuário  | postgres   |
| Senha    | admin      |
| Banco    | postgres   |

**Cliente SQL (DBeaver, DataGrip, psql ou similar)** — conecte na porta `5430` com as mesmas credenciais e execute o arquivo `src/script/001.sql`.

**3. Compile e execute o projeto pela IDE (IntelliJ recomendado).**

A classe principal é `Main.java`.

---

## Estrutura do projeto

```
src/
├── Main.java               # Entry point — janela principal com menu
├── database/
│   ├── model/              # Entidades (mapeiam as tabelas do banco)
│   └── dao/                # Acesso a dados — CRUD de cada entidade
├── view/                   # Telas Swing
├── service/                # Regras de negócio
├── script/                 # Scripts SQL
└── docs/                   # Documentação e diagramas
```

---

## Como usar

> 🚧 **Em construção** — esta seção será detalhada em breve.

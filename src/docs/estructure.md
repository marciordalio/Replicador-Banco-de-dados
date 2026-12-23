# Estrutura do Projeto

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

## Diagrama

![img.png](img.png)

---

## Modelo de dados

### replicacao_processo

Representa um processo de replicação.

| Campo      | Descrição                              |
|------------|----------------------------------------|
| ID         | Chave primária                         |
| PROCESSO   | Nome do processo                       |
| DESCRICAO  | Descrição                              |
| HABILITADO | Se o processo está ativo               |

---

### replicacao_direcao

Define a conexão de origem e destino de um processo.

| Campo           | Descrição                                          |
|-----------------|----------------------------------------------------|
| ID              | Chave primária                                     |
| PROCESSO_ID     | FK para `replicacao_processo`                      |
| DIRECAO_ORIGEM  | String de conexão JDBC do banco de origem          |
| DIRECAO_DESTINO | String de conexão JDBC do banco de destino         |
| USUARIO_ORIGEM  | Usuário do banco de origem                         |
| USUARIO_DESTINO | Usuário do banco de destino                        |
| SENHA_ORIGEM    | Senha do banco de origem                           |
| SENHA_DESTINO   | Senha do banco de destino                          |
| HABILITADO      | Se a direção está ativa                            |

---

### replicacao_processo_tabela

Define quais tabelas serão replicadas dentro de um processo, em qual ordem e com qual filtro.

| Campo           | Descrição                                                              |
|-----------------|------------------------------------------------------------------------|
| ID              | Chave primária                                                         |
| PROCESSO_ID     | FK para `replicacao_processo`                                          |
| TABELA_ORIGEM   | Nome completo da tabela no banco de origem (ex: `public.clientes`)     |
| TABELA_DESTINO  | Nome completo da tabela no banco de destino (ex: `public.clientes`)    |
| ORDEM           | Sequência de execução — respeita dependências de FK entre tabelas      |
| DS_WHERE        | Filtro SQL opcional (ex: `WHERE ativo = true`). Sem filtro = tudo      |
| HABILITADO      | Se a tabela será incluída na replicação                                |

---

## Exemplo de uso

```
BANCO_ORIGEM                          BANCO_DESTINO
(192.168.1.10:5432/db_orig)          (192.168.1.20:5432/db_dest)

    public.clientes          ─────►      public.clientes
    public.pedidos           ─────►      public.pedidos
```

> A ordem importa: `clientes` deve ser replicada antes de `pedidos` pois `pedidos` possui FK para `clientes`.

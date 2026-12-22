Replicado
--> src
----> database
-------->model
--------> dao (Data Acess Object) - CRUD
----> view - telas do sistema
----> services - regra de negócio
----> replicadorMain.java


![img.png](img.png)

static → uma cópia só, compartilhada, sem precisar de objeto.
final → nunca muda.

        tb.setProcesso(pstSelectAll.getResultSet().getString("PROCESSO"));
Tb tb = new Tb();                              // objeto vazio
tb.setProcesso(rs.getString("PROCESSO"));      // pega o valor da coluna e coloca no objeto
tb.setOutraCoisa(rs.getString("OUTRA_COLUNA")); // idem para os outros campos

result - resultao



Um exemplo de replicação com duas tabelas:

BANCO_ORIGEM                          BANCO_DESTINO
(192.168.1.10:5432/db_orig)          (192.168.1.20:5432/db_dest)

    public.clientes          ─────►      public.clientes
    public.pedidos           ─────►      public.pedidos

Como ficaria cadastrado nas três telas:

[Processo]
ID: 1
PROCESSO:  Replica Vendas
DESCRICAO: Replica clientes e pedidos para o destino
HABILITADO: ✓

[Direcao]
ID: 1
PROCESSO:        Replica Vendas  ▼
DIRECAO_ORIGEM:  jdbc:postgresql://192.168.1.10:5432/db_orig
DIRECAO_DESTINO: jdbc:postgresql://192.168.1.20:5432/db_dest
USUARIO_ORIGEM:  admin
USUARIO_DESTINO: admin
SENHA_ORIGEM:    ********
SENHA_DESTINO:   ********
HABILITADO: ✓

[Tabela 1]
ID: 1
PROCESSO:        Replica Vendas  ▼
TABELA_ORIGEM:   public.clientes
TABELA_DESTINO:  public.clientes
ORDEM:           1
DS_WHERE:        WHERE ativo = true
HABILITADO: ✓

[Tabela 2]
ID: 2
PROCESSO:        Replica Vendas  ▼
TABELA_ORIGEM:   public.pedidos
TABELA_DESTINO:  public.pedidos
ORDEM:           2
DS_WHERE:        WHERE data_pedido > '2024-01-01'
HABILITADO: ✓

A ordem importa — clientes antes de pedidos porque pedidos tem FK para clientes.

---

**[Tabela] — replicacao_processo_tabela**

Cada registro aqui diz "copie esta tabela de origem para destino, nesta ordem, com este filtro".

| Campo           | O que é                                                                 |
|-----------------|-------------------------------------------------------------------------|
| ID              | Chave primária, gerada automaticamente                                  |
| PROCESSO_ID     | FK para `replicacao_processo` — diz a qual processo esta tabela pertence|
| TABELA_ORIGEM   | Nome completo da tabela no banco de origem (ex: `public.clientes`)      |
| TABELA_DESTINO  | Nome completo da tabela no banco de destino (ex: `public.clientes`)     |
| ORDEM           | Sequência de execução — tabelas sem FK dependente vêm primeiro          |
| DS_WHERE        | Filtro SQL opcional (ex: `WHERE ativo = true`). Sem filtro = tudo       |
| HABILITADO      | `true` = será replicada, `false` = ignorada nesta execução              |

Por que a ordem importa: se `pedidos` tem uma FK apontando para `clientes`, você precisa que `clientes` já exista no destino antes de inserir `pedidos`. Por isso `clientes` fica com ORDEM = 1 e `pedidos` com ORDEM = 2. O sistema lê as tabelas ordenadas por esse campo e executa uma a uma.

Como fica no código (model → DAO):

```java
// TB_REPLICACAO_PROCESSO_TABELA.java (model)
tb.setId(rs.getLong("ID"));
tb.setTabela_origem(rs.getString("TABELA_ORIGEM"));   // pega a coluna e coloca no objeto
tb.setTabela_destino(rs.getString("TABELA_DESTINO"));
tb.setOrdem(rs.getInt("ORDEM"));
tb.setHablitado(rs.getBoolean("HABILITADO"));
tb.setDs_where(rs.getString("DS_WHERE"));
```

O campo `processo` dentro do model é um objeto `TB_REPLICACAO_PROCESSO` (não só o ID), porque assim você consegue mostrar o nome do processo na tela sem precisar fazer outra consulta.

O fluxo da tela é:
1. Clica em ADICIONAR → limpa os campos e habilita pra digitar
2. Você preenche os dados (escolhe o processo no dropdown ▼, informa as tabelas, a ordem e o filtro)
3. Clica em SALVAR → salva o novo registro

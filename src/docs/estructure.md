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
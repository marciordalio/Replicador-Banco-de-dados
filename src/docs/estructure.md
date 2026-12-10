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
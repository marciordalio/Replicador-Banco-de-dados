package database.model;

public class TB_REPLICACAO_PROCESSO_TABELA {

    private long id;
    private TB_REPLICACAO_PROCESSO processo;
    private String tabela_origem;
    private String tabela_destino;
    private Integer ordem;
    private boolean hablitado;
    private String ds_where;

    public TB_REPLICACAO_PROCESSO_TABELA(long id, String tabela_origem, String tabela_destino, Integer ordem, boolean hablitado, String ds_where) {
        this(id, null, tabela_origem, tabela_destino, ordem, hablitado, ds_where);
    }

    public TB_REPLICACAO_PROCESSO_TABELA(long id, TB_REPLICACAO_PROCESSO processo, String tabela_origem, String tabela_destino, Integer ordem, boolean hablitado, String ds_where) {
        this.id = id;
        this.processo = processo;
        this.tabela_origem = tabela_origem;
        this.tabela_destino = tabela_destino;
        this.ordem = ordem;
        this.hablitado = hablitado;
        this.ds_where = ds_where;
    }

    public TB_REPLICACAO_PROCESSO_TABELA() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public TB_REPLICACAO_PROCESSO getProcesso() {
        return processo;
    }

    public void setProcesso(TB_REPLICACAO_PROCESSO processo) {
        this.processo = processo;
    }

    public String getTabela_origem() {
        return tabela_origem;
    }

    public void setTabela_origem(String tabela_origem) {
        this.tabela_origem = tabela_origem;
    }

    public String getTabela_destino() {
        return tabela_destino;
    }

    public void setTabela_destino(String tabela_destino) {
        this.tabela_destino = tabela_destino;
    }

    public Integer getOrdem() {
        return ordem;
    }

    public void setOrdem(Integer ordem) {
        this.ordem = ordem;
    }

    public boolean isHablitado() {
        return hablitado;
    }

    public void setHablitado(boolean hablitado) {
        this.hablitado = hablitado;
    }

    public String getDs_where() {
        return ds_where;
    }

    public void setDs_where(String ds_where) {
        this.ds_where = ds_where;
    }

    @Override
    public String toString() {
        return "TB_REPLICACAO_PROCESSO_TABELA{" +
                "id=" + id +
                ", tabela_origem='" + tabela_origem + '\'' +
                ", tabela_destino='" + tabela_destino + '\'' +
                ", ordem=" + ordem +
                ", hablitado=" + hablitado +
                ", ds_where='" + ds_where + '\'' +
                '}';
    }
}

package database.model;

public class TB_REPLICACAO_DIRECAO {
    private Long id;
    private Long processoId;
    private String direcao_origem;
    private String direcao_destino;
    private String usuario_origem;
    private String usuario_destino;
    private String senha_origem;
    private String senha_destino;
    private boolean habilitado;
    private String ds_where;

    public TB_REPLICACAO_DIRECAO(String direcao_origem, String direcao_destino, String usuario_origem, String usuario_destino, String senha_origem, String senha_destino, boolean habilitado, String ds_where) {
        this.direcao_origem = direcao_origem;
        this.direcao_destino = direcao_destino;
        this.usuario_origem = usuario_origem;
        this.usuario_destino = usuario_destino;
        this.senha_origem = senha_origem;
        this.senha_destino = senha_destino;
        this.habilitado = habilitado;
        this.ds_where = ds_where;
    }

    public TB_REPLICACAO_DIRECAO(Long id) {
        this.id = id;
    }

    public TB_REPLICACAO_DIRECAO() {
    }

    public String getDirecao_origem() {
        return direcao_origem;
    }

    public void setDirecao_origem(String direcao_origem) {
        this.direcao_origem = direcao_origem;
    }

    public String getDirecao_destino() {
        return direcao_destino;
    }

    public void setDirecao_destino(String direcao_destino) {
        this.direcao_destino = direcao_destino;
    }

    public String getUsuario_origem() {
        return usuario_origem;
    }

    public void setUsuario_origem(String usuario_origem) {
        this.usuario_origem = usuario_origem;
    }

    public String getUsuario_destino() {
        return usuario_destino;
    }

    public void setUsuario_destino(String usuario_destino) {
        this.usuario_destino = usuario_destino;
    }

    public String getSenha_origem() {
        return senha_origem;
    }

    public void setSenha_origem(String senha_origem) {
        this.senha_origem = senha_origem;
    }

    public String getSenha_destino() {
        return senha_destino;
    }

    public void setSenha_destino(String senha_destino) {
        this.senha_destino = senha_destino;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public String getDs_where() {
        return ds_where;
    }

    public void setDs_where(String ds_where) {
        this.ds_where = ds_where;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProcessoId() {
        return processoId;
    }

    public void setProcessoId(Long processoId) {
        this.processoId = processoId;
    }

    @Override
    public String toString() {
        return "TB_REPLICACAO_DIRECAO{" +
                "direcao_origem='" + direcao_origem + '\'' +
                ", direcao_destino='" + direcao_destino + '\'' +
                ", usuario_origem='" + usuario_origem + '\'' +
                ", usuario_destino='" + usuario_destino + '\'' +
                ", senha_origem='" + senha_origem + '\'' +
                ", senha_destino='" + senha_destino + '\'' +
                ", habilitado=" + habilitado +
                ", ds_where='" + ds_where + '\'' +
                '}';
    }
}

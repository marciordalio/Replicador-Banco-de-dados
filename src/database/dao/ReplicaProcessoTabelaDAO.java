package database.dao;

import database.model.TB_REPLICACAO_PROCESSO_TABELA;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReplicaProcessoTabelaDAO {

    private Connection conn;


    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_DIRECAO";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_DIRECAO WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_DIRECAO (TABELA_ORIGEM, TABELA_DESTINO, ORDEM, HABILITADO, DS_WHERE) VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_DIRECAO SET TABELA_ORIGEM = ?, TABELA_DESTINO = ?, ORDEM = ?, HABILITADO = ?, DS_WHERE = ?, WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM SQL_DELETE WHERE ID = ? ";

    private PreparedStatement pstSelectAll;
    private PreparedStatement pstSelectbyId;
    private PreparedStatement pstInsert;
    private PreparedStatement pstUpdate;
    private PreparedStatement pstDelete;

    public ReplicaProcessoTabelaDAO(Connection conn) throws SQLException {
        this.conn = conn;
        this.pstSelectAll = conn.prepareStatement(SQL_SELECT_ALL);
        this.pstSelectbyId = conn.prepareStatement(SQL_SELECT_BY_ID);
        this.pstInsert = conn.prepareStatement(SQL_INSERT);
        this.pstUpdate = conn.prepareStatement(SQL_UPDATE);
        this.pstDelete = conn.prepareStatement(SQL_DELETE);
    }

    public List<TB_REPLICACAO_PROCESSO_TABELA> selectAll() throws SQLException {
        List<TB_REPLICACAO_PROCESSO_TABELA> list = new ArrayList<>();

        try (ResultSet rs = pstSelectAll.executeQuery()) {
            while (rs.next()) {
                map(rs);
            }
        }
        return list;
    }


    public TB_REPLICACAO_PROCESSO_TABELA selectById(long id) throws SQLException{
        TB_REPLICACAO_PROCESSO_TABELA tb = new TB_REPLICACAO_PROCESSO_TABELA();

        pstSelectbyId.setLong(1, id);
        try (ResultSet rs = pstSelectbyId.executeQuery()){
            return rs.next() ? map(rs) : null;
        }
    }

    public void insert(TB_REPLICACAO_PROCESSO_TABELA tb) throws SQLException{
        pstInsert.setString(1, tb.getTabela_origem());
        pstInsert.setString(2, tb.getTabela_destino());
        pstInsert.setInt(3, tb.getOrdem());
        pstInsert.setBoolean(4, tb.isHablitado());
        pstInsert.setString(5, tb.getDs_where());
        pstInsert.executeUpdate();
    }

    public void update(TB_REPLICACAO_PROCESSO_TABELA tb) throws SQLException{
        pstUpdate.setString(1, tb.getTabela_origem());
        pstUpdate.setString(2, tb.getTabela_destino());
        pstUpdate.setInt(3, tb.getOrdem());
        pstUpdate.setBoolean(4, tb.isHablitado());
        pstUpdate.setLong(5, tb.getId());
        pstUpdate.executeUpdate();
    }


    public void delete(long id) throws SQLException {
        pstDelete.setLong(1, id);
        pstDelete.executeUpdate();
    }

    public TB_REPLICACAO_PROCESSO_TABELA map(ResultSet rs) throws SQLException {
        TB_REPLICACAO_PROCESSO_TABELA tb = new TB_REPLICACAO_PROCESSO_TABELA();
        tb.setId(rs.getLong("ID"));
        tb.setTabela_origem(rs.getString("TABELA_ORIGEM"));
        tb.setTabela_destino(rs.getString("TABELA_DESTINO"));
        tb.setOrdem(rs.getInt("ORDEM"));
        tb.setHablitado(rs.getBoolean("HABILITADO"));
        tb.setDs_where(rs.getString("DS_WHERE"));
        return tb;
    }



}


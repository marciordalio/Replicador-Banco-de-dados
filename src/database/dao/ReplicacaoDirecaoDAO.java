package database.dao;

import database.model.TB_REPLICACAO_DIRECAO;
import database.model.TB_REPLICACAO_PROCESSO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReplicacaoDirecaoDAO {

    private final Connection conn;

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_DIRECAO";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_DIRECAO WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_DIRECAO (DIRECAO_ORIGEM, DIRECAO_DESTINO, USUARIO_ORIGEM, USUARIO_DESTINO, SENHA_ORIGEM, SENHA_DESTINO, HABILITADO, DS_WHERE) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_DIRECAO SET DIRECAO_ORIGEM = ?, DIRECAO_DESTINO = ?, USUARIO_ORIGEM = ?, USUARIO_DESTINO = ?, SENHA_ORIGEM = ?, SENHA_DESTINO = ?, HABILITADO = ?, DS_WHERE = ? WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM SQL_DELETE WHERE ID = ? ";

    private PreparedStatement pstSelectAll;
    private PreparedStatement pstSelectbyId;
    private PreparedStatement pstInsert;
    private PreparedStatement pstUpdate;
    private PreparedStatement pstDelete;

    public ReplicacaoDirecaoDAO(Connection conn) throws SQLException {
        this.conn = conn;
        this.pstSelectAll = conn.prepareStatement(SQL_SELECT_ALL);
        this.pstSelectbyId = conn.prepareStatement(SQL_SELECT_BY_ID);
        this.pstInsert = conn.prepareCall(SQL_INSERT);
        this.pstUpdate = conn.prepareStatement(SQL_UPDATE);
        this.pstDelete = conn.prepareStatement(SQL_DELETE);
    }

    public List<TB_REPLICACAO_DIRECAO> selectAll() throws SQLException {
        List<TB_REPLICACAO_DIRECAO> list = new ArrayList<>();

        try (ResultSet rs = pstSelectAll.executeQuery()) {
            while (rs.next()) {
                map(rs);
            }
        }
        return list;
    }

    public TB_REPLICACAO_DIRECAO selectById(long id) throws SQLException{
        TB_REPLICACAO_DIRECAO tb = new TB_REPLICACAO_DIRECAO();

        pstSelectbyId.setLong(1, id);
        try (ResultSet rs = pstSelectbyId.executeQuery()){
            return rs.next() ? map(rs) : null;
        }
    }


    public void insert(TB_REPLICACAO_DIRECAO tb) throws SQLException{
        pstInsert.setString(1, tb.getDirecao_origem());
        pstInsert.setString(2, tb.getDirecao_destino());
        pstInsert.setString(3, tb.getUsuario_origem());
        pstInsert.setString(4, tb.getUsuario_destino());
        pstInsert.setString(5, tb.getSenha_origem());
        pstInsert.setString(6, tb.getSenha_destino());
        pstInsert.setBoolean(7, tb.isHabilitado());
        pstInsert.setString(8, tb.getDs_where());
        pstInsert.executeUpdate();
    }

    public void update(TB_REPLICACAO_DIRECAO tb) throws SQLException{
        pstUpdate.setString(1, tb.getDirecao_origem());
        pstUpdate.setString(2, tb.getDirecao_destino());
        pstUpdate.setString(3, tb.getUsuario_origem());
        pstUpdate.setString(4, tb.getUsuario_destino());
        pstUpdate.setString(5, tb.getSenha_origem());
        pstUpdate.setString(6, tb.getSenha_destino());
        pstUpdate.setBoolean(7, tb.isHabilitado());
        pstUpdate.setString(8, tb.getDs_where());
        pstUpdate.setLong(9, tb.getId());
        pstUpdate.executeUpdate();
    }

    public void delete(long id) throws SQLException {
        pstDelete.setLong(1, id);
        pstDelete.executeUpdate();
    }

    public TB_REPLICACAO_DIRECAO map(ResultSet rs) throws SQLException {
        TB_REPLICACAO_DIRECAO tb = new TB_REPLICACAO_DIRECAO();
        tb.setId(rs.getLong("ID"));
        tb.setProcessoId(rs.getLong("PROCESSO_ID"));
        tb.setDirecao_origem(rs.getString("DIRECAO_ORIGEM"));
        tb.setDirecao_destino(rs.getString("DIRECAO_DESTINO"));
        tb.setUsuario_origem(rs.getString("USUARIO_ORIGEM"));
        tb.setUsuario_destino(rs.getString("USUARIO_DESTINO"));
        tb.setSenha_origem(rs.getString("SENHA_ORIGEM"));
        tb.setSenha_destino(rs.getString("SENHA_DESTINO"));
        tb.setHabilitado(rs.getBoolean("HABILITADO"));
        tb.setDs_where(rs.getString("DS_WHERE"));
        return tb;
    }
}


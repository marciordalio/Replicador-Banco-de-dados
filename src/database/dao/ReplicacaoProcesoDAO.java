package database.dao;


import database.model.TB_REPLICACAO_PROCESSO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReplicacaoProcesoDAO {

    private final Connection conn;

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_PROCESSO";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_PROCESSO WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_PROCESSO (PROCESSO, DESCRICAO, HABILITADO) VALUES (?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_PROCESSO SET PROCESSO = ?, DESCRICAO = ?, HABILITADO = ? WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM SQL_DELETE WHERE ID = ? ";

    private PreparedStatement pstSelectAll;
    private PreparedStatement pstSelectbyId;
    private PreparedStatement pstInsert;
    private PreparedStatement pstUpdate;
    private PreparedStatement pstDelete;

    public ReplicacaoProcesoDAO(Connection conn) throws SQLException {
        this.conn = conn;
        this.pstSelectAll = conn.prepareStatement(SQL_SELECT_ALL);
        this.pstSelectbyId = conn.prepareStatement(SQL_SELECT_BY_ID);
        this.pstInsert = conn.prepareCall(SQL_INSERT);
        this.pstUpdate = conn.prepareStatement(SQL_UPDATE);
        this.pstDelete = conn.prepareStatement(SQL_DELETE);
    }

    public List<TB_REPLICACAO_PROCESSO> selectAll() throws SQLException {
        List<TB_REPLICACAO_PROCESSO> list = new ArrayList<>();

        try (ResultSet rs = pstSelectAll.executeQuery()) {
            while (rs.next()) {
                map(rs);
            }
        }
        return list;
    }


    public TB_REPLICACAO_PROCESSO selectById(long id) throws SQLException{
        TB_REPLICACAO_PROCESSO tb = new TB_REPLICACAO_PROCESSO();

        pstSelectbyId.setLong(1, id);
        try (ResultSet rs = pstSelectbyId.executeQuery()){
            return rs.next() ? map(rs) : null;
        }
    }

    public void insert(TB_REPLICACAO_PROCESSO tb) throws SQLException{
        pstInsert.setString(1, tb.getProcesso());
        pstInsert.setString(2, tb.getDescricao());
        pstInsert.setBoolean(3, tb.isHabilitado());
        pstInsert.executeUpdate();
    }



    public void update(TB_REPLICACAO_PROCESSO tb) throws SQLException{
        pstUpdate.setString(1, tb.getProcesso());
        pstUpdate.setString(2, tb.getDescricao());
        pstUpdate.setBoolean(3, tb.isHabilitado());
        pstUpdate.setLong(4, tb.getId());
        pstUpdate.executeUpdate();
    }

    public void delete(long id) throws SQLException {
        pstDelete.setLong(1, id);
        pstDelete.executeUpdate();
    }

    public TB_REPLICACAO_PROCESSO map(ResultSet rs) throws SQLException {
        TB_REPLICACAO_PROCESSO tb = new TB_REPLICACAO_PROCESSO();
        tb.setId(rs.getLong("ID"));
        tb.setProcesso(rs.getString("PROCESSO"));
        tb.setDescricao(rs.getString("DESCRICAO"));
        tb.setHabilitado(rs.getBoolean("HABILITADO"));
        return tb;
    }
}

package database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrigemDAO {

    private Connection conn;

    private PreparedStatement pstSelect;

    public OrigemDAO(Connection conn) {
        this.conn = conn;
    }

    public ResultSet SelectCommandOrgiem(final String tabela, String ds_where) throws SQLException {
        pstSelect = conn.prepareStatement("SELECT * FROM " + tabela + " WHERE " + ds_where);
        System.out.println("Select origem " + " SELECT * FROM " +  tabela + " WHERE " + ds_where);
        return pstSelect.executeQuery();
    }

}

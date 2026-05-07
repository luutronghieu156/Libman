package dao;

import java.sql.*;
import model.Reader;

public class ReaderDAO extends DAO {

    public ReaderDAO() {
        super();
    }

    public boolean saveReader(Reader reader) {
        String sql = "INSERT INTO Reader (Userid, numberOfBorrowedDocument) VALUES (?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, reader.getUserId());
            ps.setInt(2, reader.getNumberOfBorrowedDocument());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

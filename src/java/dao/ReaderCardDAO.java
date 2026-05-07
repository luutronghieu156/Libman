package dao;

import java.sql.*;
import model.ReaderCard;

public class ReaderCardDAO extends DAO {

    public ReaderCardDAO() {
        super();
    }

    public boolean saveReaderCard(ReaderCard readerCard) {
        String sql = "INSERT INTO ReaderCard (ReaderUserid, registerDay) VALUES (?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, readerCard.getReaderUserId());
            ps.setDate(2, new java.sql.Date(readerCard.getRegisterDay().getTime()));

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

 
}

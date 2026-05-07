/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import model.LoanSlip;
        
public class LoanSlipDAO extends DAO {
    
    public LoanSlip getLoanSlipByDocumentId (int id) {
        LoanSlip loanSlip = null;
        String sql = """
            SELECT ls.id, ls.readerUserid, ls.borrowedDate, ls.expectedReturnDate,
                   u.fullName AS readerName
            FROM LoanSlip ls
            JOIN LoanDetail ld ON ls.id = ld.LoanSlipid
            JOIN Reader r ON ls.ReaderUserid = r.Userid
            JOIN User u ON r.Userid = u.id
            WHERE ld.Documentid = ?
        """;

        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()) {
                loanSlip = new LoanSlip();
                loanSlip.setId(rs.getInt("id"));
                loanSlip.setReaderUserid(rs.getInt("ReaderUserid"));
                loanSlip.setBorrowedDate(rs.getDate("borrowedDate"));
                loanSlip.setExpectedReturnDate(rs.getDate("expectedReturnDate"));
                loanSlip.setReaderName(rs.getString("readerName"));
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return loanSlip;
    }
}

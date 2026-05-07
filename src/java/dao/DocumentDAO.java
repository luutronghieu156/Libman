/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import model.Document;

public class DocumentDAO extends DAO {

    public List<Document> getDocumentsByDateRange(Date start, Date end) {
        List<Document> list = new ArrayList<>();
        String sql = """
            SELECT d.id, d.name, d.author, d.category,
                   ls.borrowedDate, ls.expectedReturnDate, u.fullName AS readerName
            FROM LoanSlip ls
            JOIN LoanDetail ld ON ls.id = ld.LoanSlipid
            JOIN Document d ON ld.Documentid = d.id
            JOIN Reader r ON ls.ReaderUserid = r.Userid
            JOIN User u ON r.Userid = u.id
            WHERE ls.borrowedDate BETWEEN ? AND ?
            ORDER BY ls.borrowedDate ASC
        """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, start);
            ps.setDate(2, end);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Document doc = new Document();
                doc.setId(rs.getInt("id"));
                doc.setName(rs.getString("name"));
                doc.setAuthor(rs.getString("author"));
                doc.setCategory(rs.getString("category"));
                doc.setBorrowDate(rs.getDate("borrowedDate"));
                doc.setExpectedReturnDate(rs.getDate("expectedReturnDate"));
                doc.setReaderName(rs.getString("readerName"));
                list.add(doc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}


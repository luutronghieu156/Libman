/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Document;
import model.FineSlip;
import model.LoanDetail;

public class LoanDetailDAO extends DAO {

    public List<LoanDetail> getLoanDetailByLoanSlipId(int id) {
        List<LoanDetail> list = new ArrayList<>();

        String sql = """
            SELECT 
                ld.id AS LoanDetailId,
                ld.status,
                
                d.id AS DocumentId,
                d.name,
                
                lslip.borrowedDate,
                lslip.expectedReturnDate,
                
                u_reader.fullName AS readerName,
                
                fs.id AS FineSlipId,
                fs.actualReturnDate,
                fs.fee,
                fs.LibraryStaffUserid AS LibraryStaffId,
                u_finer.fullName AS LibraryStaffName

            FROM 
                LoanDetail ld
                
            -- Bắt buộc phải có LoanSlip vì ta lọc theo nó
            INNER JOIN 
                LoanSlip lslip ON ld.LoanSlipid = lslip.id

            -- Tùy chọn (có thể Document đã bị xóa)
            LEFT JOIN 
                Document d ON ld.Documentid = d.id

            -- Tùy chọn (có thể Reader đã bị xóa)
            LEFT JOIN 
                Reader r ON ld.ReaderUserid = r.Userid

            -- Tùy chọn (liên kết với Reader)
            LEFT JOIN 
                User u_reader ON r.Userid = u_reader.id

            -- Tùy chọn (có thể không bị phạt)
            LEFT JOIN 
                FineSlip fs ON ld.FineSlipid = fs.id

            -- Tùy chọn (liên kết với FineSlip)
            LEFT JOIN 
                LibraryStaff ls_finer ON fs.LibraryStaffUserid = ls_finer.Userid

            -- Tùy chọn (liên kết với LibraryStaff)
            LEFT JOIN 
                User u_finer ON ls_finer.Userid = u_finer.id

            WHERE 
                ld.LoanSlipid = ?
            """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LoanDetail loanDetail = new LoanDetail();

                loanDetail.setId(rs.getInt("LoanDetailId"));
                loanDetail.setStatus(rs.getString("status"));

                // --- Map Document ---
                Document doc = new Document();
                doc.setId(rs.getInt("DocumentId")); // Sẽ là 0 nếu null
                doc.setName(rs.getString("name")); // Sẽ là null
                doc.setBorrowDate(rs.getDate("borrowedDate"));
                doc.setExpectedReturnDate(rs.getDate("expectedReturnDate"));
                doc.setReaderName(rs.getString("readerName")); // Sẽ là null

                loanDetail.setDocument(doc);

                // --- Map FineSlip
                if (!rs.wasNull()) {
                    FineSlip fineSlip = new FineSlip();
                   
                    fineSlip.setId("fineSlipId"); 
                    
                    fineSlip.setActualReturnDate(rs.getDate("actualReturnDate"));
                    fineSlip.setFee(rs.getDouble("fee"));
                    fineSlip.setLibraryStaffId(rs.getString("LibraryStaffId"));
                    fineSlip.setLibraryStaffName(rs.getString("LibraryStaffName"));

                    loanDetail.setFineSlip(fineSlip);
                }
              
                
                list.add(loanDetail);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Trong một ứng dụng thực tế, bạn nên log lỗi này
        }

        return list;
    }
}
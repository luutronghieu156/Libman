/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.LoanDetailDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.LoanDetail;

public class LoanDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String loanSlipIdParam = request.getParameter("loanSlipId");

        if (loanSlipIdParam == null || loanSlipIdParam.isEmpty()) {
            response.getWriter().println("Thiếu tham số loanSlipId!");
            return;
        }

        try {
            int loanSlipId = Integer.parseInt(loanSlipIdParam);

            LoanDetailDAO loanDetailDAO = new LoanDetailDAO();
            List<LoanDetail> loanDetails = loanDetailDAO.getLoanDetailByLoanSlipId(loanSlipId);
            
            request.setAttribute("loanDetailList", loanDetails);
            request.getRequestDispatcher("LoanDetailView.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.getWriter().println("loanSlipId không hợp lệ!");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi khi lấy dữ liệu chi tiết phiếu mượn!");
        }
    }
}


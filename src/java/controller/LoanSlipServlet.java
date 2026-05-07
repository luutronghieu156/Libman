/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.LoanSlipDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.LoanSlip;

public class LoanSlipServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String documentIdStr = request.getParameter("documentId");
        
        if(documentIdStr != null) {
            int documentId = Integer.parseInt(documentIdStr);
            LoanSlipDAO loanSlipDAO = new LoanSlipDAO();
            LoanSlip loanSlip = loanSlipDAO.getLoanSlipByDocumentId(documentId);
            
            request.setAttribute("loanSlip", loanSlip);
            RequestDispatcher dispatcher = request.getRequestDispatcher("DocumentDetailView.jsp");
            dispatcher.forward(request, response);
        } else {
            response.sendRedirect("StatView.jsp");
        }
                    
    }
}

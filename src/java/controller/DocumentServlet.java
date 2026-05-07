/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DocumentDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.util.*;
import model.Document;

public class DocumentServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");

        Date startDate = Date.valueOf(startDateStr);
        Date endDate = Date.valueOf(endDateStr);

        DocumentDAO documentDAO = new DocumentDAO();
        List<Document> borrowedList = documentDAO.getDocumentsByDateRange(startDate, endDate);

        request.setAttribute("borrowedList", borrowedList);
        RequestDispatcher rd = request.getRequestDispatcher("StatView.jsp");
        rd.forward(request, response);
    }
}


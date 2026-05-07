package controller;

import dao.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import model.*;

public class ReaderCardServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullName");
        String sex = request.getParameter("sex");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        Date dob = Date.valueOf(request.getParameter("dob"));
        String role = "reader";
        Date registerDay = new Date(System.currentTimeMillis());

        User user = new User(0, username, password, fullName, dob, sex, phone, email, role);
        UserDAO userDAO = new UserDAO();
        int userId = userDAO.saveUser(user);

        if (userId > 0) {
            Reader reader = new Reader(userId);
            ReaderDAO readerDAO = new ReaderDAO();
            boolean readerAdded = readerDAO.saveReader(reader);

            if (readerAdded) {
                ReaderCard readerCard = new ReaderCard(userId, registerDay);
                ReaderCardDAO readerCardDAO = new ReaderCardDAO();
                boolean cardAdded = readerCardDAO.saveReaderCard(readerCard);

                if (cardAdded) {
                    response.sendRedirect("LibraryHomeView.jsp");
                    return;
                }
            }
        }

        response.getWriter().println("Đăng ký thất bại! Vui lòng thử lại.");
    }
}

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    String role = (user != null) ? user.getRole() : "unknown";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang chủ thư viện</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: "Segoe UI", sans-serif;
            background-image: url('<%= request.getContextPath() %>/images/thuvien.jpg');
            background-position: center center;
            color: #fff;
        }

        .container {
            text-align: center;
            background-color: rgba(255, 255, 255, 0.15);
            backdrop-filter: blur(10px);
            padding: 40px 60px;
            border-radius: 20px;
            box-shadow: 0 8px 25px rgba(0,0,0,0.2);
        }

        h2 {
            margin-bottom: 30px;
            font-size: 28px;
            font-weight: 600;
        }

        .button-group {
            display: flex;
            justify-content: center;
            gap: 20px;
            flex-wrap: wrap;
        }

        .btn {
            background-color: #fff;
            color: #333;
            border: none;
            border-radius: 8px;
            padding: 12px 25px;
            font-size: 16px;
            font-weight: 500;
            cursor: pointer;
            transition: all 0.3s ease;
        }

        .btn:hover {
            background-color: #5563DE;
            color: #fff;
            transform: translateY(-3px);
            box-shadow: 0 6px 15px rgba(0,0,0,0.2);
        }

        .role {
            display: inline-block;
            background: #fff;
            color: #5563DE;
            padding: 5px 10px;
            border-radius: 5px;
            font-weight: bold;
            margin-top: 5px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Xin chào, <%= user.getFullName() %>!</h2>

        <div class="button-group" style="margin-top: 30px;">
            <% if ("reader".equalsIgnoreCase(user.getRole())) { %>
                <button class="btn" onclick="location.href='BorrowBook.jsp'">Mượn sách</button>
                <button class="btn" onclick="location.href='ReaderProfile.jsp'">Thông tin cá nhân</button>
            <% } else if ("libraryStaff".equalsIgnoreCase(user.getRole())) { %>
                <button class="btn" onclick="location.href='ManageBooks.jsp'">Quản lý sách</button>
                <button class="btn" onclick="location.href='ManageReaders.jsp'">Quản lý độc giả</button>
            <% } else if ("managementStaff".equalsIgnoreCase(user.getRole())) { %>
                <button class="btn" onclick="location.href='StatView.jsp'">Xem thống kê</button>
            <% }%>
            
        </div>
    </div>
</body>
</html>

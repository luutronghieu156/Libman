<%@ page import="java.util.List" %>
<%@ page import="model.Document" %>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thống kê tài liệu</title>
    <style>
        body {
            font-family: "Segoe UI", sans-serif;
            background-color: #f9fbfd;
            text-align: center;
        }
        .container {
            margin-top: 40px;
        }
        form {
            margin-bottom: 20px;
        }
        input[type="date"], input[type="submit"] {
            padding: 8px 12px;
            margin: 5px;
            border-radius: 8px;
            border: 1px solid #ccc;
        }
        input[type="submit"] {
            background-color: #4a90e2;
            color: white;
            cursor: pointer;
        }
        input[type="submit"]:hover {
            background-color: #357abd;
        }
        table {
            margin: 20px auto;
            border-collapse: collapse;
            width: 85%;
            background: white;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 10px 15px;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #4a90e2;
            color: white;
        }
        tr:hover {
            background-color: #f1f1f1;
        }
        a {
            color: #007bff;
            text-decoration: none;
            font-weight: 500;
        }

        a:hover {
            text-decoration: underline;
            color: #0056b3;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>📚 Thống kê tài liệu mượn theo thời gian</h2>

    <form action="DocumentServlet" method="post">
        <label>Từ ngày:</label>
        <input type="date" name="startDate" required>
        <label>Đến ngày:</label>
        <input type="date" name="endDate" required>
        <input type="submit" value="Xem thống kê">
    </form>

    <table>
        <tr>
            <th>Tên tài liệu</th>
            <th>Tác giả</th>
            <th>Thể loại</th>
            <th>Người mượn</th>
            <th>Ngày mượn</th>
            <th>Ngày hẹn trả</th>
        </tr>
        <%
            List<model.Document> list = (List<model.Document>) request.getAttribute("borrowedList");
            if (list != null && !list.isEmpty()) {
                for (model.Document d : list) {
        %>
        <tr>
            <td><a href="LoanSlipServlet?documentId=<%= d.getId()%>"><%= d.getName()%> </a></td>          
            <td><%= d.getAuthor() %></td>
            <td><%= d.getCategory() %></td>
            <td><%= d.getReaderName() %></td>
            <td><%= d.getBorrowDate() %></td>
            <td><%= d.getExpectedReturnDate() %></td>
        </tr>
        <%      }
            } else if (request.getAttribute("borrowedList") != null) { %>
        <tr><td colspan="6">Không có tài liệu nào được mượn trong khoảng thời gian này.</td></tr>
        <% } %>
    </table>
</div>
</body>
</html>

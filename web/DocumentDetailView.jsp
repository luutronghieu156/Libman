<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.LoanSlip" %>
<html>
<head>
    <title>Chi tiết tài liệu</title>
    <style>
        body {
            font-family: "Segoe UI", Arial, sans-serif;
            background-color: #f8f9fb;
            margin: 40px;
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 20px;
        }

        table {
            width: 70%;
            margin: 0 auto;
            border-collapse: collapse;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            background-color: white;
            border-radius: 8px;
            overflow: hidden;
        }

        th {
            background-color: #4285f4;
            color: white;
            text-align: left;
            padding: 12px 16px;
            width: 30%;
            font-weight: 600;
        }

        td {
            padding: 12px 16px;
            border-bottom: 1px solid #eee;
        }

        tr:last-child td {
            border-bottom: none;
        }

        a {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #4285f4;
            text-decoration: none;
            font-weight: 500;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<%
    LoanSlip loanSlip = (LoanSlip) request.getAttribute("loanSlip");
    if (loanSlip != null) {
%>
    <h2>Thông tin chi tiết tài liệu</h2>
    <table>
        <tr><th>ID LoanSlip</th><td>
                <a class="link" href="LoanDetailServlet?loanSlipId=<%= loanSlip.getId() %>">
                    <%= loanSlip.getId() %>
                </a>
            </td></tr>
        <tr><th>Reader ID</th><td><%= loanSlip.getReaderUserid() %></td></tr>
        <tr><th>Tên người mượn</th><td><%= loanSlip.getReaderName() %></td></tr>
        <tr><th>Ngày mượn</th><td><%= loanSlip.getBorrowedDate() %></td></tr>
        <tr><th>Ngày trả dự kiến</th><td><%= loanSlip.getExpectedReturnDate() %></td></tr>
    </table>
<%
    } else {
%>
    <p style="text-align:center; color: red;">Không tìm thấy thông tin cho tài liệu này.</p>
<%
    }
%>
    <a href="StatView.jsp">← Quay lại</a>
</body>
</html>

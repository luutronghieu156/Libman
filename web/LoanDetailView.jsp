<%@page import="java.util.List"%>
<%@page import="model.LoanDetail"%>
<%@page import="model.Document"%>
<%@page import="model.FineSlip"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Loan Detail Information</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="bg-light">

    <div class="container mt-5">
        <h2 class="mb-4 text-center text-primary">Loan Detail Information</h2>

        <%
            // Lấy danh sách đã được set từ Servlet
            List<LoanDetail> list = (List<LoanDetail>) request.getAttribute("loanDetailList");
            if (list == null || list.isEmpty()) {
        %>
            <div class="alert alert-warning text-center">No Loan Detail found for this LoanSlip.</div>
        <%
            } else {
        %>

        <table class="table table-bordered table-hover shadow-sm">
            <thead class="table-primary">
                <tr>
                    <th>#</th>
                    <th>Document ID</th>
                    <th>Document Name</th>
                    <th>Borrow Date</th>
                    <th>Expected Return</th>
                    <th>Reader</th>
                    <th>Status</th>
                    <th>Fine Fee</th>
                    <th>Fine Date</th>
                    <th>Library Staff</th> 
                </tr>
            </thead>
            <tbody>
                <%
                    int i = 1;
                    for (LoanDetail ld : list) {
                        // Lấy các đối tượng con
                        Document doc = ld.getDocument();
                        FineSlip fine = ld.getFineSlip(); // Sẽ là null nếu không có phiếu phạt
                %>
                <tr>
                    <td><%= i++ %></td>
                    
                    <td><%= doc != null ? doc.getId() : "N/A" %></td>
                    <td><%= doc != null ? doc.getName() : "N/A" %></td>
                    <td><%= doc != null && doc.getBorrowDate() != null ? doc.getBorrowDate() : "N/A" %></td>
                    <td><%= doc != null && doc.getExpectedReturnDate() != null ? doc.getExpectedReturnDate() : "N/A" %></td>
                    <td><%= doc != null ? doc.getReaderName() : "N/A" %></td>
                    
                    <td><%= ld.getStatus() %></td>
                    
                    <td><%= fine != null ? fine.getFee() : "0" %></td>
                    <td><%= fine != null && fine.getActualReturnDate() != null ? fine.getActualReturnDate() : "N/A" %></td>
                    
                    <td><%= fine != null ? fine.getLibraryStaffName() : "N/A" %></td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <% } %>

        <div class="text-center mt-4">
             <a href="javascript:history.back()" class="btn btn-secondary">← Back</a>
        </div>
    </div>

</body>
</html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Invoice History - J-Stock</title>
            <style>
                body {
                    font-family: sans-serif;
                    margin: 20px;
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-top: 20px;
                }

                th,
                td {
                    border: 1px solid #ccc;
                    padding: 10px;
                    text-align: left;
                }

                th {
                    background-color: #f4f4f4;
                }
            </style>
        </head>

        <body>
            <h1>Invoice History</h1>
            <div class="nav">
                <a href="products">Back to Inventory</a>
            </div>

            <table>
                <thead>
                    <tr>
                        <th>Invoice ID</th>
                        <th>Customer</th>
                        <th>Date</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="inv" items="${invoices}">
                        <tr>
                            <td>${inv.id}</td>
                            <td>${inv.customerName}</td>
                            <td>${inv.invoiceDate}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </body>

        </html>
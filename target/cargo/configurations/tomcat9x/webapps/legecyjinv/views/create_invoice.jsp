<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Create Invoice - J-Stock</title>
            <style>
                body {
                    font-family: sans-serif;
                    margin: 20px;
                }

                .item-row {
                    margin-bottom: 10px;
                    border-bottom: 1px dashed #ccc;
                    padding-bottom: 5px;
                }
            </style>
        </head>

        <body>
            <h1>Create Invoice</h1>
            <form action="invoices" method="POST">
                <label>Customer Name:</label>
                <input type="text" name="customerName" required>
                <br><br>

                <h3>Select Items</h3>
                <c:forEach var="p" items="${products}">
                    <div class="item-row">
                        <input type="checkbox" name="productId" value="${p.id}">
                        <strong>${p.name}</strong> (Available: ${p.stock}) - $${p.price}
                        <br>
                        Quantity: <input type="number" name="quantity" value="1" min="1" max="${p.stock}"
                            style="width: 50px;">
                    </div>
                </c:forEach>

                <button type="submit" style="padding: 10px 20px;">Generate Invoice & Update Stock</button>
            </form>
            <br>
            <a href="invoices">Back to History</a>
        </body>

        </html>
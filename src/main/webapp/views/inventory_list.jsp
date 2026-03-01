<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Inventory List - J-Stock</title>
    <style>
        body { font-family: sans-serif; margin: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
        th { background-color: #f4f4f4; }
        .nav { margin-bottom: 20px; }
        .nav a { margin-right: 15px; text-decoration: none; color: blue; }
        .nav a:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <h1>J-Stock & Invoice System</h1>
    <div class="nav">
        <a href="products">Inventory</a>
        <a href="invoices?action=create">Create Invoice</a>
        <a href="invoices">Invoice History</a>
        <a href="products?action=add">Add Item</a>
    </div>

    <h2>Inventory Management</h2>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Product Name</th>
                <th>Stock</th>
                <th>Price</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="p" items="${products}">
                <tr>
                    <td>${p.id}</td>
                    <td>${p.name}</td>
                    <td id="stock-${p.id}">${p.stock}</td>
                    <td>$${p.price}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>

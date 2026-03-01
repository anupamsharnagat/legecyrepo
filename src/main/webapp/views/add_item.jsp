<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html>

    <head>
        <title>Add Item - J-Stock</title>
        <style>
            body {
                font-family: sans-serif;
                margin: 20px;
            }

            form {
                width: 300px;
                display: flex;
                flex-direction: column;
                gap: 10px;
            }

            input,
            button {
                padding: 8px;
            }
        </style>
    </head>

    <body>
        <h1>Add New Item</h1>
        <form action="products" method="POST">
            <label>Name:</label>
            <input type="text" name="name" required>

            <label>Initial Stock:</label>
            <input type="number" name="stock" required>

            <label>Price:</label>
            <input type="number" step="0.01" name="price" required>

            <button type="submit">Add Product</button>
        </form>
        <br>
        <a href="products">Back to List</a>
    </body>

    </html>
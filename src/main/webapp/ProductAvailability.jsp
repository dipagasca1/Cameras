<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    if (session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<html>
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <link rel="stylesheet" href="style.css"> 

</head>
<body>

<!-- ✅ Logout Button -->
<div class="logout">
    <form action="logout" method="post">
        <input type="submit" value="Logout">
    </form>
</div>

<!-- ✅ Product Availability Check -->
<div class="container">
    <h2>Check Product Availability</h2>
    <form action="check" method="get">
        <input type="text" name="productId" placeholder="Enter Product ID" required />
        <input type="submit" value="Check Availability" />
    </form>

    <!-- ✅ Mostrar mensaje de error si no se encuentra -->
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <!-- ✅ Mostrar datos si existe el producto -->
    <c:if test="${not empty product}">
        <div class="result">
            <p><strong>Product ID:</strong> ${product.id}</p>
            <p><strong>Product Name:</strong> ${product.name}</p>
            <p><strong>Status:</strong>
                <c:choose>
                    <c:when test="${isAvailable}">
                        <span class="available">Available</span>
                    </c:when>
                    <c:otherwise>
                        <span class="unavailable">Unavailable</span>
                    </c:otherwise>
                </c:choose>
            </p>
        </div>
    </c:if>
</div>

<footer>
    <p>&copy; 2025 Sellers - All rights reserved</p>
</footer>
</body>
</html>

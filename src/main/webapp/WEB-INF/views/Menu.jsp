<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Menu</title>
</head>
<body>
<h2>Restaurant Menu</h2>
<p>Category: ${empty param.category ? "vegetarian" : param.category}</p>
<p><a href="${pageContext.request.contextPath}/menu?category=vegetarian">Vegetarian menu endpoint</a></p>
<p><a href="${pageContext.request.contextPath}/menu?category=dessert">Dessert menu endpoint</a></p>
<p><a href="${pageContext.request.contextPath}/">Back to home</a></p>
</body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Demo1</title>
</head>
<body>
<h1>Demo1 Spring MVC App</h1>
<h2>Bai 1</h2>
<p><a href="${pageContext.request.contextPath}/orders">View all orders</a></p>
<p><a href="${pageContext.request.contextPath}/orders/1">View order 1</a></p>

<h2>Bai 2</h2>
<p><a href="${pageContext.request.contextPath}/menu">View default menu category</a></p>
<p><a href="${pageContext.request.contextPath}/menu-page?category=vegetarian">Open menu JSP</a></p>

<h2>Bai 3</h2>
<p><a href="${pageContext.request.contextPath}/orders/bai3/1">Open bai 3 order detail</a></p>
</body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Order Detail</title>
</head>
<body>
<h2>Order Information</h2>
<p>Order ID: ${orderId}</p>
<p>${orderDetail}</p>
<p><a href="${pageContext.request.contextPath}/">Back to home</a></p>
</body>
</html>

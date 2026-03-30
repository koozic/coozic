<%@ page import="com.example.test.Price" %><%--
  Created by IntelliJ IDEA.
  User: soldesk
  Date: 2026-03-12
  Time: 오후 5:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    Price price = (Price) request.getAttribute("price");


%>
<div>각 <%=price.getPrice()%>원 씩<%=price.getName()%>에게 보내셈</div>

</body>
</html>

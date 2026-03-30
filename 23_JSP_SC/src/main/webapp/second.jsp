<%--
  Created by IntelliJ IDEA.
  User: soldesk
  Date: 2026-03-17
  Time: 오후 1:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title></title>
</head>
<body>
2222222222222222222222

파라미터:${a}
<br>
어트리뷰트:${b}
<hr>
세션:${c}
세션:${sessionScope.c}<br>
쿠키:${cookie.d.value}
<hr>
<form action="third-c"  >
    <input type="text" value="${param.a}" name="a">
    <button >thirdC로 요청</button>

</form>
<hr>
<h2 onclick="location.href='third-c?b=${b}'">thried c로 요청</h2>
</body>
</html>

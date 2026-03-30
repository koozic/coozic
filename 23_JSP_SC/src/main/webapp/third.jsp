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
    <title>Title</title>
</head>
<body>
3333333333333333333333333333

파라미터:${param.a}
<br>
어트리뷰트:${b}
<hr>
세션:${c}

<hr>
세션:${c}<br>
세션:${sessionScope.c}<br><!--세션으로 만들엇따면 세션스코프를 꼭 적어줘 그래야 혼동안생겨-->
쿠키:${cookie.d.value}
</body>
</html>

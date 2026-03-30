<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>

<%--
  .jsp사용이유
  값 읽으려고 :EL로해결
  ---------
  조건문,반복문
  출력형식
  이동,포함

  .jsp 에서만 동작.

  1.JSP표준 액션 태크(정품)
    .jsp에서 기본적으로 사용가능

    2.jstl(사제)
        .기본에 없음.














--%>

    <h1>index 1pag~~~~~</h1>
<%--<jsp:forward page="index2.jsp"></jsp:forward>--%>
<jsp:include page="index2.jsp"></jsp:include>
</body>
</html>
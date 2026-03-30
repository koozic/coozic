<%--
  1.jsp 표준 액션태크:정품 include사용해봄

  2.jstl(사제):jstl.jar필요

--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <style type="text/css">
        div {
            text-align: center;
        }

        .item {
            width: 50%;
            border-bottom: 1px solid black;
        }

        .item-row:hover {
            background-color: tomato;
            cursor: pointer;
        }
    </style>
</head>
<body>
${age}살이네요
<c:if test="${age>=20}">
    <h1>안녕하세요</h1>

</c:if>
<c:if test="${age<20}">
    <h1>안녕</h1>
</c:if>
<!--
if,elseif,else

-->
<c:choose>
    <c:when test="${age>=20}">
        어서오세요
    </c:when>
    <c:when test="${age>10}">어서와~</c:when>
    <c:otherwise>안녀어엉</c:otherwise>


</c:choose>

<c:forEach begin="1" end="3" step="2" >
    <h1>ㅎㅅㅎ</h1>
</c:forEach>
<!-- step에 음수는 불가 /다른 방법사용해라-->
<c:forEach begin="1" end="${age}" var="aa" step="1">
${aa}
    ㅋㅋㅋㅋ
</c:forEach>
<c:forEach items="${ar}" var="aa">
    ${aa}
</c:forEach><hr>
<c:forEach var="menu" items="${menus}">
    ${menu.name}/${menu.price}

</c:forEach>

<div style="border: 2px solid red; width: 300px">
    <div style="display: flex">
        <div class="item name">번호</div>
        <div class="item name">메뉴명</div>
        <div class="item price">가격</div>
    </div>
    <c:forEach var="menu" items="${menus}" varStatus="st">
    <div class="item-row" style="display: flex" >
        <div class="item index">${st.count}</div>
        <div class="item name">${menu.name}</div>
        <div class="item price">${menu.price}</div>
    </div>
    </c:forEach>


</div>
<hr>
<c:forEach var="i" begin="1" end="10" varStatus="st">
    ${st.end+1-i}


</c:forEach>
<c:forEach var="i" begin="1" end="10" >
    <c:set var="v" value="${11-i}"></c:set>
    <c:out value="${v}"></c:out>
</c:forEach>
</body>
</html>

<%--
  Created by IntelliJ IDEA.
  User: soldesk
  Date: 2026-03-13
  Time: 오후 3:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%--<% Student st1 = (Student) request.getAttribute("student"); %>--%>

<%--이름:<%=st1.getName()%>--%>

<%--중간:<%=st1.getMid()%>--%>

<%--기말:<%=st1.getLast()%>--%>

<%--평균:<%=st1.getAvg()%>--%>

<%--등급:<%=st1.getGrade()%>--%>

<!--
.jsp파일에 자바사용이유
값을 받으려고
-조건문,반복문
-출력형식 때문에 String.format()

EL(Expression Language)
값 읽을때
연산자 사용 가능
import필요 없음
값이 없으면 넘어감.


EL-parameter 읽기:${param.이름}
    -attribute읽기:${애트리뷰트이름}
    -Object 읽기:${이름.멤버변수}
    기본형[] or ArrayList[]:${이름[인덱스]}
    -객체[]               :${이름[인덱스].멤버변수}
-->
<hr>

이름:${param.n}
중간:${param.m}
기말:${student.last}
평점:${student.avg}
등급:${student.grade}

<hr>
a:${a}
b:${b}
c:${c[0]},${c[1]},${c[2]}
d:${d[0].grade},${d[1].avg}
<hr>
${e}<br>
${e[1].name}

${e[0].name} /${e[0].grade}
${e[2].name},${e[2].avg},${e[2].grade}



</body>
</html>

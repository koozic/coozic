<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: soldesk
  Date: 2026-03-19
  Time: 오전 10:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<link rel="stylesheet" href="CSS.css">
<script>
    function  deleteMember(nooo){
    let ok=    confirm("진짱?");
    if(ok) {



        location.href='del?num='+nooo;
    }
    }

    function updateMemberName(nnn,naaame) {
        let name = prompt('edit?', naaame)
        //   alert(name)
        if (name != "" && name != null) {
            location.href = 'up?num=' + nnn + '&name=' + name;//이건 포스트불가 이미 위에 다보여줌 파라미터를}


        }
    }
</script>
<html>
<head>
    <title>Title</title>
   
</head>
<body>
<div>
   <div>나이</div>
<c:forEach var="m" items="${members}">
    <div>

 <span class="name-click" onclick="updateMemberName('${m.no}', '${m.name}')">
         ${m.name}
 </span>
      <span>${m.age}</span>
        <button onclick="deleteMember('${m.no}')">del</button></div>
</c:forEach>
</div>
</body>
</html>

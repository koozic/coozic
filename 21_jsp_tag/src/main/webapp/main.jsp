<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>JSP - Hello World</title>
  <link rel="stylesheet" href="css/index.css">

  

</head>
<body>
<div class="header">
  <a href="/tag_war_exploded">cw's place</a>
</div>
<div class="nav">
  <a href="a">A</a>
  <a href="b">B</a>
  <a href="c">C</a>
  <a href="unit">unit</a>
  <a href="bmi">bmi</a>

</div>
<div class="main">
  <jsp:include page="${contentPage}"></jsp:include>



</div>
<div class="footer">

  information,..

</div>


</body>
</html>
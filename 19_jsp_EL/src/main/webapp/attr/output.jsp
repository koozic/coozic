<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>



	
	<h1>계산 결과</h1>
	
	<div>
	<div>상품 가격 : ${param.p} %></div>
	<div>지불한 돈 :  ${param.m}</div>
	<div>잔돈 :  ${rr.ex}</div>
	<div>멘트 :  ${rr.say}</div>
	</div>
	
	<hr>
	${rr.price} <br>
	${rr.money}


</body>
</html>
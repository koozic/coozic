<%@page import="java.text.DecimalFormat"%>
<%@ page import="com.unit.UnitVO" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
@font-face {
    font-family: 'CookieRun-Regular';
    src: url('https://cdn.jsdelivr.net/gh/projectnoonnu/noonfonts_2001@1.1/CookieRun-Regular.woff');
}

.unit out body{
   font-family: 'CookieRun-Regular', sans-serif;

    background:#f4f6f8;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.unit out body > div{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0 4px 10px rgba(0,0,0,0.1);
    width:280px;
}

.unit out body > div > div:first-child{
    font-size:20px;
    font-weight:bold;
    margin-bottom:15px;
    text-align:center;
}

.unit out form div{
    font-weight:bold;
    margin-top:10px;
    margin-bottom:5px;
    text-align:center;
}

.unit out input, select{
    width:100%;
    padding:8px;
    margin-bottom:8px;
    border:1px solid #ccc;
    border-radius:5px;
    box-sizing:border-box;
}

button{
    width:100%;
    padding:10px;
    margin-top:10px;
    border:none;
    background:#4CAF50;
    color:white;
    font-size:15px;
    border-radius:5px;
    cursor:pointer;
}

button:hover{
    background:#45a049;
}
</style>

</head>
<body>
<div class="unit out">
	<div style="background-color: ${unit.colorBg}">
		<div>변환 결과</div>
				<div>${unit.num}<span style ="color:${unit.color};">${unit.unit}</span></div>
				<div>↓</div>
				<div>${unit.result}<span style ="color:${unit.color};">${unit.result}</span></div>
		
				<button onclick="history.back()">돌아가기</button>
	</div>
</div>
	


</body>
</html>
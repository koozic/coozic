<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<%--

--%>
<form action="hello-servlet">
    <div>
        <div>
            낸사람 : <input type="text" name="name"/>
        </div>
        <div>
            같이 먹은사람: <input type="number" name="pool"/>
        </div>
        <div>
            결제 금액: <input type="number" name="price"/>
        </div>
        <div>
            <button>계산</button>
        </div>
    </div>
</form>
</body>
</html>
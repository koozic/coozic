<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>JSTL Format Master</title>
    <style type="text/css">
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            padding: 30px;
            color: #333;
        }

        /* 기존 포맷 연습 데이터 영역 */
        .practice-section {
            background: white;
            padding: 20px;
            border-radius: 10px;
            border-left: 5px solid #ff6347; /* Tomato 포인트 */
            margin-bottom: 30px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            line-height: 1.8;
        }

        .practice-section h3 { margin-top: 0; color: #ff6347; }
        .label { font-weight: bold; color: #666; width: 250px; display: inline-block; }

        /* 간식 리스트 테이블 스타일 */
        .snack-container {
            max-width: 900px;
            background: white;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 4px 20px rgba(0,0,0,0.1);
        }

        .table-header {
            display: flex;
            background: #343a40;
            color: white;
            font-weight: bold;
            padding: 15px 0;
        }

        .item-row {
            display: flex;
            border-bottom: 1px solid #eee;
            transition: 0.2s;
        }

        .item-row:hover {
            background-color: #fff5f2; /* 연한 토마토색 느낌 */
            cursor: pointer;
        }

        .col { flex: 1; padding: 15px; text-align: center; }
        .col-s { flex: 0.5; } /* 번호 칸 */

        .price-text { color: #d9534f; font-weight: bold; }
        .date-text { color: #6c757d; font-size: 0.9em; }
    </style>
</head>
<body>

<div class="practice-section">
    <h3>🧪 Format Practice Area</h3>
    <div><span class="label">Raw a:</span> ${a}</div>
    <div><span class="label">Number(a):</span> <fmt:formatNumber value="${a}"/></div>
    <div><span class="label">Currency(a):</span> <fmt:formatNumber value="${a}" type="currency" currencySymbol="$"/></div>
    <hr>
    <div><span class="label">Number(b):</span> <fmt:formatNumber value="${b}"/></div>
    <div><span class="label">Percent(b):</span> <fmt:formatNumber value="${b}" type="percent"/></div>
    <div><span class="label">Pattern(0.00000):</span> <fmt:formatNumber value="${b}" pattern="0.00000"/></div>
    <div><span class="label">Pattern(#.#####):</span> <fmt:formatNumber value="${b}" pattern="#.#####"/></div>
    <hr>
    <div><span class="label">Pattern(0,00.000):</span> <fmt:formatNumber value="${b}" pattern="0,00.000"/></div>
    <div><span class="label">Pattern(#,##.###):</span> <fmt:formatNumber value="${b}" pattern="#,##.###"/></div>
    <div><span class="label">Pattern(#,##.00):</span> <fmt:formatNumber value="${c}" pattern="#,##.00"/></div>
    <hr>
    <div><span class="label">Date Raw:</span> ${d}</div>
    <div><span class="label">Date Default:</span> <fmt:formatDate value="${d}"/></div>
    <div><span class="label">Date Short:</span> <fmt:formatDate value="${d}" type="date" dateStyle="short"/></div>
    <div><span class="label">Date Long:</span> <fmt:formatDate value="${d}" type="date" dateStyle="long"/></div>
    <div><span class="label">Time Short:</span> <fmt:formatDate value="${d}" type="time" timeStyle="short"/></div>
    <div><span class="label">Pattern(yyyy-MM-dd /hh:mm):</span> <fmt:formatDate value="${d}" pattern="yyyy-MM-dd /hh:mm"/></div>
</div>

<div class="snack-container">
    <div class="table-header">
        <div class="col col-s">No</div>
        <div class="col">품명</div>
        <div class="col">가격</div>
        <div class="col">입고일</div>
    </div>

    <c:forEach var="snack" items="${snack}" varStatus="st">
        <div class="item-row">
            <div class="col col-s">${st.count}</div>
            <div class="col"><strong>${snack.name}</strong></div>
            <div class="col price-text">
                <fmt:formatNumber value="${snack.price}" type="currency" />
            </div>
            <div class="col date-text">
                <fmt:formatDate value="${snack.date}" pattern="yyyy-MM-dd"/>
            </div>
        </div>
    </c:forEach>
</div>

</body>
</html>
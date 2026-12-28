<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Лабораторная работа</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header>
    <h1><c:out value="${initParam.student}"/></h1>
    <p>Группа: <c:out value="${initParam.group}"/>, вариант: <c:out value="${initParam.variant}"/></p>
</header>
<main>
    <section>
        <%@ include file="/WEB-INF/plot.jspf" %>
    </section>
    <section>
        <form id="form" method="post" action="${pageContext.request.contextPath}/controller" novalidate>
            <label>X (от -5 до 3) <input type="text" name="x" id="x" maxlength="20"></label>
            <label>Y (от -5 до 5) <input type="text" name="y" id="y" maxlength="20"></label>
            <fieldset>
                <legend>R</legend>
                <c:forEach var="i" begin="1" end="5">
                    <label class="box"><input type="checkbox" name="r" value="${i}"> ${i}</label>
                </c:forEach>
            </fieldset>
            <p id="message" role="alert"></p>
            <button type="submit">Проверить</button>
        </form>
    </section>
</main>
<div class="scroll">
<table>
    <thead><tr><th>X</th><th>Y</th><th>R</th><th>Результат</th><th>Время</th><th>Выполнение, мкс</th></tr></thead>
    <tbody>
    <c:forEach var="p" items="${applicationScope.results}">
        <tr data-x="${p.x}" data-y="${p.y}" data-r="${p.r}" data-hit="${p.hit}">
            <td>${p.x}</td><td>${p.y}</td><td>${p.r}</td>
            <td>${p.hit ? 'Попадание' : 'Промах'}</td>
            <td class="time" data-time="${p.timestamp}"></td>
            <td>${p.executionTime}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</div>
<script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>

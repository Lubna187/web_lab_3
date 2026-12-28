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
<h1>Результат проверки</h1>
<c:choose>
    <c:when test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:when>
    <c:otherwise>
        <p class="verdict">${result.hit ? 'Точка попала в область' : 'Точка не попала в область'}</p>
        <div class="scroll">
        <table>
            <thead><tr><th>X</th><th>Y</th><th>R</th><th>Результат</th></tr></thead>
            <tbody>
            <tr data-x="${result.x}" data-y="${result.y}" data-r="${result.r}" data-hit="${result.hit}">
                <td>${result.x}</td><td>${result.y}</td><td>${result.r}</td>
                <td>${result.hit ? 'Попадание' : 'Промах'}</td>
            </tr>
            </tbody>
        </table>
        </div>
        <%@ include file="/WEB-INF/plot.jspf" %>
    </c:otherwise>
</c:choose>
<p><a href="${pageContext.request.contextPath}/controller">Новый запрос</a></p>
<script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>

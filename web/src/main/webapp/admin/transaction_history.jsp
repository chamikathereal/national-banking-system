<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Transaction History</title>
</head>
<body>
<h2>Transaction History for Account: ${accountNumber}</h2>

<table border="1">
    <tr>
        <th>Type</th>
        <th>Amount</th>
        <th>Status</th>
        <th>Timestamp</th>
        <th>Description</th>
    </tr>
    <c:forEach var="t" items="${transactions}">
        <tr>
            <td>${t.type}</td>
            <td>${t.amount}</td>
            <td>${t.status}</td>
            <td>${t.timestamp}</td>
            <td>${t.description}</td>
        </tr>
    </c:forEach>
</table>

<a href="${pageContext.request.contextPath}/admin/user-accounts">Back to User List</a>
</body>
</html>

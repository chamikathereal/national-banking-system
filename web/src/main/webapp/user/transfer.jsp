<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Fund Transfer</title>
</head>
<body>
    <h2>Transfer Funds</h2>
    <form method="post" action="${pageContext.request.contextPath}/user/transfer">
        <label for="fromAccount">From Account:</label>
        <select id="fromAccount" name="fromAccount">
            <c:forEach var="account" items="${accounts}">
                <option value="${account.accountNumber}">${account.accountNumber}</option>
            </c:forEach>
        </select><br/><br/>

        <label for="toAccount">To Account:</label>
        <input type="text" id="toAccount" name="toAccount" required/><br/><br/>

        <label for="amount">Amount:</label>
        <input type="number" id="amount" name="amount" step="0.01" required/><br/><br/>

        <label for="description">Description:</label>
        <input type="text" id="description" name="description"/><br/><br/>

        <input type="submit" value="Transfer"/>
    </form>
    <a href="${pageContext.request.contextPath}/user/account-overview">Back to Accounts</a>
    <c:if test="${not empty error}">
        <p style="color:red;">${error}</p>
    </c:if>
    <c:if test="${not empty message}">
        <p style="color:green;">${message}</p>
    </c:if>
</body>
</html>

<%--
  Created by IntelliJ IDEA.
  User: ASUS
  Date: 7/10/2025
  Time: 2:13 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Account Overview</title>
</head>
<body>
<h2>Your Accounts</h2>
<table>
    <tr>
        <th>Account Number</th>
        <th>Balance</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>
    <%-- Loop through accounts attribute set by AccountOverviewServlet --%>
    <c:forEach var="account" items="${accounts}">
        <tr>
            <td>${account.accountNumber}</td>
            <td>${account.balance}</td>
            <td>${account.status}</td>
            <td>
<%--                <a href="user/transactionHistory?accountNumber=${account.accountNumber}">View Transactions</a>--%>
                <a href="${pageContext.request.contextPath}/user/transaction-history?accountNumber=${account.accountNumber}">View Transactions</a>

            </td>
        </tr>
    </c:forEach>
</table>
<a href="${pageContext.request.contextPath}/user/transfer">Make a Transfer</a>
</body>
</html>

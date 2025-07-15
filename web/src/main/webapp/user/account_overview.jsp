<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Account Overview</title>
</head>
<body>
<h2>Your Accounts</h2>
<table border="1">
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
<a href="${pageContext.request.contextPath}/user/schedule-transfer">Schedule a Transfer</a>

<!-- ✅ UPDATED PART: Add single Edit Profile button -->
<br/><br/>
<a href="${pageContext.request.contextPath}/user/edit-profile">Edit Profile</a>

</body>
</html>

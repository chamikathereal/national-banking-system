<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>All Users & Accounts</title>
</head>
<body>
<h2>All Users and Their Accounts</h2>

<table border="1">
    <tr>
        <th>Full Name</th>
        <th>Username</th>
        <th>Account Number</th>
        <th>Mobile Number</th>
        <th>Balance</th>
        <th>Status</th>
        <th>Type</th>
        <th>Interest Rate</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="user" items="${users}">
        <c:forEach var="account" items="${user.accounts}">
            <tr>
                <td>${user.firstName} ${user.lastName}</td>
                <td>${user.username}</td>
                <td>${account.accountNumber}</td>
                <td>${user.mobileNumber}</td>
                <td>${account.balance}</td>
                <td>${account.status}</td>
                <td>${account.accountType}</td>
                <td>${account.interestRate}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/transaction-history?accountNumber=${account.accountNumber}">
                        View Transactions
                    </a>
                    |
                    <a href="${pageContext.request.contextPath}/admin/edit-user?accountNumber=${account.accountNumber}">
                        Edit
                    </a>
                </td>
            </tr>
        </c:forEach>
    </c:forEach>
</table>

</body>
</html>

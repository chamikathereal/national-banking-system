<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Account Overview</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<h2 class="mb-4">👋 Hello, ${user.firstName} ${user.lastName}</h2>

<div class="mt-4 mb-4">
    <a class="btn btn-primary me-2" href="${pageContext.request.contextPath}/user/transfer">Make a Transfer</a>
    <a class="btn btn-secondary me-2" href="${pageContext.request.contextPath}/user/schedule-transfer">Schedule a
        Transfer</a>
    <a class="btn btn-outline-success" href="${pageContext.request.contextPath}/user/request-loan">Request Loan</a>
    <a class="btn btn-outline-dark" href="${pageContext.request.contextPath}/user/edit-profile">Edit Profile</a>
    <a class="btn btn-danger" href="${pageContext.request.contextPath}/logout">Logout</a>
</div>

<c:forEach var="account" items="${accounts}">
    <c:if test="${account.balance lt 1000}">
        <div class="alert alert-warning" role="alert">
            ⚠️ Account <strong>${account.accountNumber}</strong> has a low balance of LKR ${account.balance}.
        </div>
    </c:if>
</c:forEach>

<table class="table table-bordered table-hover">
    <thead class="table-dark">
    <tr>
        <th>Account Number</th>
        <th>Balance (LKR)</th>
        <th>Status</th>
        <th>Transactions</th>
        <th>Loans</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="account" items="${accounts}">
        <tr>
            <td>${account.accountNumber}</td>

            <td>
                    ${account.balance}
                <c:if test="${account.balance lt 100}">
                    <span class="badge bg-warning text-dark ms-2">Low</span>
                </c:if>
            </td>

            <td>
                <c:choose>
                    <c:when test="${account.status eq 'ACTIVE'}">
                        <span class="badge bg-success">Active</span>
                    </c:when>
                    <c:otherwise>
                        <span class="badge bg-danger">Frozen</span>
                    </c:otherwise>
                </c:choose>
            </td>

            <td>
                <a class="btn btn-sm btn-outline-primary"
                   href="${pageContext.request.contextPath}/user/transaction-history?accountNumber=${account.accountNumber}">
                    View Transactions
                </a>
            </td>
            <td>
                <a href="${pageContext.request.contextPath}/user/loan-history" class="btn btn-outline-primary">My Loan Requests</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
    <title>All Users & Accounts</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">

<div class="container py-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>All Users and Their Accounts</h2>
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-outline-secondary">
            ← Back to Dashboard
        </a>
    </div>

    <c:if test="${empty users}">
        <div class="alert alert-warning">No users/accounts found.</div>
    </c:if>

    <div class="table-responsive shadow-sm bg-white rounded">
        <table class="table table-striped table-hover align-middle mb-0">
            <thead class="table-dark">
            <tr>
                <th>Full Name</th>
                <th>Username</th>
                <th>Account Number</th>
                <th>Mobile Number</th>
                <th>Balance (LKR)</th>
                <th>Status</th>
                <th>Type</th>
                <th>Interest Rate</th>
                <th class="text-center">Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="user" items="${users}">
                <c:forEach var="account" items="${user.accounts}">
                    <tr>
                        <td>${user.firstName} ${user.lastName}</td>
                        <td>${user.username}</td>
                        <td>${account.accountNumber}</td>
                        <td>${user.mobileNumber}</td>
                        <td>${account.balance}</td>
                        <td>
                                <span class="badge
                                    ${account.status == 'ACTIVE' ? 'bg-success' : 'bg-secondary'}">
                                        ${account.status}
                                </span>
                        </td>
                        <td>${account.accountType}</td>
                        <td>
                            <c:choose>
                                <c:when test="${account.interestRate != null}">
                                    ${account.interestRate}
                                </c:when>
                                <c:otherwise>-</c:otherwise>
                            </c:choose>
                        </td>
                        <td class="text-center">
                            <a href="${pageContext.request.contextPath}/admin/transaction-history?accountNumber=${account.accountNumber}"
                               class="btn btn-sm btn-outline-primary me-1" title="View Transactions">
                                <i class="bi bi-card-list"></i> Transactions
                            </a>
                            <a href="${pageContext.request.contextPath}/admin/edit-user?accountNumber=${account.accountNumber}"
                               class="btn btn-sm btn-outline-warning" title="Edit User & Account">
                                <i class="bi bi-pencil-square"></i> Edit
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </c:forEach>
            </tbody>
        </table>
    </div>

</div>

<!-- Bootstrap Icons CDN for icons -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

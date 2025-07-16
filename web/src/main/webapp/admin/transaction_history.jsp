<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
    <title>Transaction History - Account: ${accountNumber}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">

<div class="container py-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="mb-0">Transaction History for Account: <span class="text-primary">${accountNumber}</span></h2>
        <div>
            <a href="${pageContext.request.contextPath}/admin/user-accounts" class="btn btn-outline-primary">
                Back to User List
            </a>
        </div>
    </div>

    <c:if test="${empty transactions}">
        <div class="alert alert-warning">No transactions found for this account.</div>
    </c:if>

    <div class="table-responsive shadow-sm bg-white rounded">
        <table class="table table-bordered table-hover mb-0 align-middle text-center">
            <thead class="table-dark">
            <tr>
                <th>Type</th>
                <th>Amount (LKR)</th>
                <th>Status</th>
                <th>Date & Time</th>
                <th>Description</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="t" items="${transactions}">
                <tr>
                    <td>${t.type}</td>
                    <td>
                        <c:choose>
                            <c:when test="${t.amount lt 0}">
                                <span class="text-danger">LKR ${t.amount}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="text-success">LKR +${t.amount}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <c:choose>
                            <c:when test="${t.status eq 'SUCCESS'}">
                                <span class="badge bg-success">${t.status}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bg-danger">${t.status}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${t.formattedTimestamp}</td>
                    <td>${t.description}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

    <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-outline-secondary me-2 mt-3">
        ← Back to Dashboard
    </a>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

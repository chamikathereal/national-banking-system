<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
    <title>Admin - Edit User Account</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">

<div class="container py-5">

    <h2 class="mb-4">Edit User & Account Details</h2>

    <div class="d-flex justify-content-between align-items-center mb-4">

        <div>
            <a href="${pageContext.request.contextPath}/admin/user-accounts" class="btn btn-outline-primary">
                Back to User List
            </a>
        </div>
    </div>

    <c:if test="${not empty error}">
        <div class="alert alert-danger mt-4" role="alert">${error}</div>
    </c:if>
    <c:if test="${not empty message}">
        <div class="alert alert-success mt-4" role="alert">${message}</div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/admin/edit-user" novalidate>
        <input type="hidden" name="accountNumber" value="${account.accountNumber}"/>

        <div class="mb-3">
            <label for="username" class="form-label">Username</label>
            <input type="text" readonly class="form-control-plaintext" id="username" name="username"
                   value="${user.username}">
        </div>

        <div class="mb-3">
            <label for="firstName" class="form-label">First Name <span class="text-danger">*</span></label>
            <input type="text" class="form-control" id="firstName" name="firstName" value="${user.firstName}" required>
        </div>

        <div class="mb-3">
            <label for="lastName" class="form-label">Last Name <span class="text-danger">*</span></label>
            <input type="text" class="form-control" id="lastName" name="lastName" value="${user.lastName}" required>
        </div>

        <div class="mb-3">
            <label for="mobileNumber" class="form-label">Mobile Number <span class="text-danger">*</span></label>
            <input type="text" class="form-control" id="mobileNumber" name="mobileNumber" value="${user.mobileNumber}"
                   required>
        </div>

        <div class="mb-3">
            <label for="status" class="form-label">Status</label>
            <select class="form-select" id="status" name="status">
                <option value="ACTIVE" ${account.status == 'ACTIVE' ? 'selected' : ''}>ACTIVE</option>
                <option value="INACTIVE" ${account.status == 'INACTIVE' ? 'selected' : ''}>INACTIVE</option>
            </select>
        </div>

        <div class="mb-3">
            <label for="accountType" class="form-label">Account Type</label>
            <select class="form-select" id="accountType" name="accountType">
                <option value="SAVINGS" ${account.accountType == 'SAVINGS' ? 'selected' : ''}>SAVINGS</option>
                <option value="CURRENT" ${account.accountType == 'CURRENT' ? 'selected' : ''}>CURRENT</option>
            </select>
        </div>

        <div class="mb-4">
            <label for="interestRate" class="form-label">Interest Rate <span class="text-danger">*</span></label>
            <input type="text" class="form-control" id="interestRate" name="interestRate"
                   value="${account.interestRate}" required>
        </div>

        <button type="submit" class="btn btn-primary w-100">Update User & Account</button>
    </form>

    <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-outline-secondary me-2 mt-3">
        ← Back to Dashboard
    </a>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

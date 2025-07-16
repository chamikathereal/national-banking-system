<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
    <title>Create New Bank Account</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">

<div class="container py-5">
    <h2 class="mb-4 text-center">Create New Bank Account</h2>

    <c:if test="${not empty message}">
        <div class="alert alert-success" role="alert">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger" role="alert">${error}</div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/admin/create-account" class="bg-white p-4 rounded shadow-sm">

        <div class="row g-3">

            <div class="col-md-6">
                <label for="firstName" class="form-label">First Name</label>
                <input type="text" id="firstName" name="firstName" class="form-control" required/>
            </div>

            <div class="col-md-6">
                <label for="lastName" class="form-label">Last Name</label>
                <input type="text" id="lastName" name="lastName" class="form-control" required/>
            </div>

            <div class="col-md-6">
                <label for="mobileNumber" class="form-label">Mobile Number</label>
                <input type="tel" id="mobileNumber" name="mobileNumber" class="form-control" pattern="[0-9]{10,15}" required/>
                <div class="form-text">Enter valid mobile number (digits only).</div>
            </div>

            <div class="col-md-6">
                <label for="accountNumber" class="form-label">Account Number</label>
                <input type="text" id="accountNumber" name="accountNumber" class="form-control" value="${nextAccountNumber}" readonly/>
            </div>

            <div class="col-md-6">
                <label for="balance" class="form-label">Initial Balance (LKR)</label>
                <input type="number" step="0.01" id="balance" name="balance" class="form-control" required/>
            </div>

            <div class="col-md-6">
                <label for="interestRate" class="form-label">Interest Rate (e.g., 0.03)</label>
                <input type="number" step="0.0001" id="interestRate" name="interestRate" class="form-control"/>
            </div>

            <div class="col-md-6">
                <label for="status" class="form-label">Status</label>
                <select id="status" name="status" class="form-select" required>
                    <option value="ACTIVE">ACTIVE</option>
                    <option value="INACTIVE">INACTIVE</option>
                </select>
            </div>

            <div class="col-md-6">
                <label for="accountType" class="form-label">Account Type</label>
                <select id="accountType" name="accountType" class="form-select" required>
                    <option value="SAVINGS">SAVINGS</option>
                    <option value="CURRENT">CURRENT</option>
                </select>
            </div>

            <div class="col-md-6">
                <label for="username" class="form-label">Customer Username</label>
                <input type="text" id="username" name="username" class="form-control" required/>
            </div>

            <div class="col-md-6">
                <label for="role" class="form-label">User Role</label>
                <select id="role" name="role" class="form-select" required>
                    <option value="CUSTOMER">CUSTOMER</option>
                    <option value="STAFF">STAFF</option>
                    <option value="ADMIN">ADMIN</option>
                </select>
            </div>

        </div>

        <div class="mt-4 d-flex justify-content-between align-items-center">
            <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-outline-secondary">
                ← Back to Dashboard
            </a>
            <button type="submit" class="btn btn-primary px-5">Create Account</button>
        </div>

    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

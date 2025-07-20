<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/admin/dashboard">Admin Panel</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"
                aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/create-account">Create Account</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/user-accounts">Users Accounts</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/audit-logs">Audit Logs</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="container my-5">

    <h1 class="mb-4 text-center">Welcome to the Admin Dashboard</h1>

    <div class="row g-4 mb-5">

        <!-- Example summary cards (You can replace values with dynamic data) -->
        <div class="col-md-3">
            <div class="card text-white bg-success shadow-sm">
                <div class="card-body">
                    <h5 class="card-title">Total Users</h5>
                    <p class="card-text fs-3">5</p>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card text-white bg-info shadow-sm">
                <div class="card-body">
                    <h5 class="card-title">Total Accounts</h5>
                    <p class="card-text fs-3">12</p>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card text-white bg-warning shadow-sm">
                <div class="card-body">
                    <h5 class="card-title">Pending Transfers</h5>
                    <p class="card-text fs-3">6</p>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card text-white bg-danger shadow-sm">
                <div class="card-body">
                    <h5 class="card-title">Failed Logins</h5>
                    <p class="card-text fs-3">3</p>
                </div>
            </div>
        </div>

    </div>

    <div class="d-flex flex-wrap justify-content-center gap-3">

        <a href="${pageContext.request.contextPath}/admin/create-account" class="btn btn-primary btn-lg px-4">Create Account</a>
        <a href="${pageContext.request.contextPath}/admin/user-accounts" class="btn btn-secondary btn-lg px-4">Users Accounts</a>
        <a href="${pageContext.request.contextPath}/admin/loan-requests" class="btn btn-info btn-lg px-4 text-white">Review Loan</a>
        <a href="${pageContext.request.contextPath}/admin/audit-logs" class="btn btn-info btn-lg px-4 text-white">Audit Logs</a>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-danger btn-lg px-4">Logout</a>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

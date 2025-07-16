<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Edit Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<div class="row d-flex justify-content-center">
    <div class="col-md-8">

        <h2 class="mb-4">Edit Your Profile</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">❌ ${error}</div>
        </c:if>
        <c:if test="${not empty message}">
            <div class="alert alert-success" role="alert">✅ ${message}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/user/edit-profile" class="row g-3">

            <div class="col-md-6">
                <label class="form-label">Username</label>
                <input type="text" name="username" value="${user.username}" class="form-control" readonly>
            </div>

            <div class="col-md-6">
                <label class="form-label">Mobile Number</label>
                <input type="text" name="mobileNumber" value="${user.mobileNumber}" class="form-control" required>
            </div>

            <div class="col-md-6">
                <label class="form-label">First Name</label>
                <input type="text" value="${user.firstName}" class="form-control" readonly>
            </div>

            <div class="col-md-6">
                <label class="form-label">Last Name</label>
                <input type="text" value="${user.lastName}" class="form-control" readonly>
            </div>

            <div class="col-md-6">
                <label class="form-label">New Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>

            <div class="col-md-6">
                <label class="form-label">Confirm Password</label>
                <input type="password" name="confirmPassword" class="form-control" required>
            </div>

            <div class="col-12">
                <button type="submit" class="btn btn-primary">🔒 Update Profile</button>
                <a href="${pageContext.request.contextPath}/user/account-overview" class="btn btn-secondary ms-2">⬅️ Back to Overview</a>
            </div>
        </form>

    </div>
</div>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Loan Request</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="container mt-5">

<div class="row d-flex justify-content-center">
    <div class="col-8">

        <h2 class="mb-4">Request a Loan</h2>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <c:if test="${not empty message}">
            <div class="alert alert-success">${message}</div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/user/request-loan">

            <div class="col-md-12 mb-3">
                <label for="accountNumber" class="form-label">Account</label>
                <select name="accountNumber" id="accountNumber" class="form-select" required>
                    <c:forEach var="account" items="${accounts}">
                        <option value="${account.accountNumber}">
                                ${account.accountNumber} - LKR ${account.balance}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-12 mb-3">
                <label for="amount" class="form-label">Loan Amount (LKR)</label>
                <input type="number" min="5000" step="0.01" class="form-control" id="amount" name="amount" required/>
            </div>
            <div class="col-md-12">
                <button type="submit" class="btn btn-primary">Submit Loan Request</button>
                <a href="${pageContext.request.contextPath}/user/account-overview" class="btn btn-secondary ms-2">⬅️
                    Back to Accounts</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>

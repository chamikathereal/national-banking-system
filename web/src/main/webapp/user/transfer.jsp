<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Fund Transfer</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<div class="row d-flex justify-content-center">
    <div class="col-8">

        <h2 class="mb-4">Transfer Funds</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                ⚠️ ${error}
            </div>
        </c:if>
        <c:if test="${not empty message}">
            <div class="alert alert-success" role="alert">
                ✅ ${message}
            </div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/user/transfer" class="row g-3">

            <div class="col-md-12">
                <label for="fromAccount" class="form-label">From Account</label>
                <select id="fromAccount" name="fromAccount" class="form-select" required>
                    <c:forEach var="account" items="${accounts}">
                        <option value="${account.accountNumber}">
                                ${account.accountNumber} - LKR ${account.balance}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="col-md-12">
                <label for="toAccount" class="form-label">To Account</label>
                <input type="text" id="toAccount" name="toAccount" class="form-control" required/>
            </div>

            <div class="col-md-12">
                <label for="amount" class="form-label">Amount (LKR)</label>
                <input type="number" id="amount" name="amount" step="0.01" class="form-control" required/>
            </div>

            <div class="col-md-12">
                <label for="description" class="form-label">Description</label>
                <input type="text" id="description" name="description" class="form-control"/>
            </div>

            <div class="col-12">
                <button type="submit" class="btn btn-primary">💸 Transfer</button>
                <a href="${pageContext.request.contextPath}/user/account-overview" class="btn btn-secondary ms-2">⬅️
                    Back to Accounts</a>
            </div>
        </form>

    </div>
</div>

</body>
</html>

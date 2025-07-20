<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>My Loan Requests</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="container mt-5">
<div class="row d-flex justify-content-center">
    <div class="col-10">
        <h2 class="mb-4">Requested Loans for Account: <span class="text-primary">${accountNumber}</span></h2>

        <div class="table-responsive">
            <table class="table table-bordered table-hover">
                <thead class="table-dark">
                <tr>
                    <th>Request Date</th>
                    <th>Account No</th>
                    <th>Amount (LKR)</th>
                    <th>Status</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="loan" items="${loans}">
                    <tr>
                        <td>${loan.requestDateTime}</td>
                        <td>${loan.account.accountNumber}</td>
                        <td>${loan.amount}</td>
                        <td>
          <span class="badge
            <c:choose>
              <c:when test="${loan.status == 'APPROVED'}">bg-success</c:when>
              <c:when test="${loan.status == 'REJECTED'}">bg-danger</c:when>
              <c:otherwise>bg-secondary</c:otherwise>
            </c:choose>">${loan.status}</span>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
        <a href="${pageContext.request.contextPath}/user/account-overview" class="btn btn-secondary mt-3">⬅️ Back to
            Accounts</a>
    </div>
</div>
</body>
</html>

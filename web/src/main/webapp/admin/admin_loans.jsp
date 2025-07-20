<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Loan Requests</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="container mt-5">
<div class="row d-flex justify-content-center">
    <div class="col-10">
        <h2 class="mb-4">All Loan Requests</h2>
        <c:if test="${not empty message}">
            <div class="alert alert-success">${message}</div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <div class="table-responsive">
            <table class="table table-bordered table-hover">
                <thead class="table-dark">
                <tr>
                    <th>Account No</th>
                    <th>User Name</th>
                    <th>User</th>
                    <th>Request Date</th>
                    <th>Amount (LKR)</th>
                    <th>Status</th>

                </tr>
                </thead>
                <tbody>
                <c:forEach var="loan" items="${loans}">
                    <tr>
                        <td>${loan.account.accountNumber}</td>
                        <td>${loan.account.user.username}</td>
                        <td>${loan.account.user.firstName} ${loan.account.user.lastName}</td>
                        <td>${loan.requestDateTime}</td>
                        <td>${loan.amount}</td>

                        <td>
                            <c:choose>
                                <c:when test="${loan.status == 'PENDING'}">
                                    <form method="post" style="display:inline;"
                                          action="${pageContext.request.contextPath}/admin/loan-requests">
                                        <input type="hidden" name="loanId" value="${loan.id}"/>
                                        <button type="submit" name="action" value="approve"
                                                class="btn btn-success btn-sm">
                                            Approve
                                        </button>
                                        <button type="submit" name="action" value="reject"
                                                class="btn btn-danger btn-sm">
                                            Reject
                                        </button>
                                    </form>
                                </c:when>
                                <c:otherwise>
      <span class="badge
        <c:choose>
          <c:when test="${loan.status == 'APPROVED'}">bg-success</c:when>
          <c:when test="${loan.status == 'REJECTED'}">bg-danger</c:when>
          <c:otherwise>bg-secondary</c:otherwise>
        </c:choose>">${loan.status}</span>
                                </c:otherwise>
                            </c:choose>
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

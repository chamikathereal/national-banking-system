<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Transaction History</title>
  <!-- ✅ Bootstrap 5 CDN -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<div class="row d-flex justify-content-center">
  <div class="col-10">
    <h2 class="mb-4">Transaction History for Account: <span class="text-primary">${accountNumber}</span></h2>

    <div class="table-responsive">
      <table class="table table-bordered table-striped table-hover align-middle">
        <thead class="table-dark">
        <tr>
          <th scope="col">Date & Time</th>
          <th scope="col">Type</th>
          <th scope="col">Amount</th>
          <th scope="col">Status</th>
          <th scope="col">Description</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="tx" items="${transactions}">
          <tr>
            <td>${tx.formattedTimestamp}</td>
            <td>${tx.type}</td>
            <td>
              <c:choose>
                <c:when test="${tx.amount lt 0}">
                  <span class="text-danger">LKR ${tx.amount}</span>
                </c:when>
                <c:otherwise>
                  <span class="text-success">LKR +${tx.amount}</span>
                </c:otherwise>
              </c:choose>
            </td>
            <td>
                                <span class="badge ${tx.status == 'SUCCESS' ? 'bg-success' : 'bg-danger'}">
                                    ${tx.status}
                                </span>
            </td>
            <td>${tx.description}</td>
          </tr>
        </c:forEach>
        <c:if test="${empty transactions}">
          <tr>
            <td colspan="5" class="text-center text-muted">No transactions found for this account.</td>
          </tr>
        </c:if>
        </tbody>
      </table>
    </div>

    <a href="${pageContext.request.contextPath}/user/account-overview" class="btn btn-secondary mt-3">⬅️ Back to Accounts</a>
  </div>
</div>

</body>
</html>

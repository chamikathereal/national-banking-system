<%--
  Created by IntelliJ IDEA.
  User: ASUS
  Date: 7/10/2025
  Time: 2:13 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Transaction History</title>
</head>
<body>
<h2>Transaction History for Account: ${accountNumber}</h2>
<table border="1">
  <tr>
    <th>Date/Time</th>
    <th>Type</th>
    <th>Amount</th>
    <th>Status</th>
    <th>Description</th>
  </tr>
  <c:forEach var="tx" items="${transactions}">
    <tr>
      <td>${tx.timestamp}</td>
      <td>${tx.type}</td>
      <td>${tx.amount}</td>
      <td>${tx.status}</td>
      <td>${tx.description}</td>
    </tr>
  </c:forEach>
</table>
<a href="${pageContext.request.contextPath}/account-overview">>Back to Accounts</a>
</body>
</html>

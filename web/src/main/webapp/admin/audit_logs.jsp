<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
    <title>System Audit Logs</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">

<div class="container py-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>System Audit Logs</h2>
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-outline-secondary">
            ← Back to Dashboard
        </a>
    </div>

    <c:if test="${empty auditLogs}">
        <div class="alert alert-warning">No audit logs available.</div>
    </c:if>

    <div class="table-responsive shadow-sm bg-white rounded">
        <table class="table table-bordered table-hover align-middle mb-0">
            <thead class="table-dark text-center">
            <tr>
                <th>Username</th>
                <th>Action</th>
                <th>Outcome</th>
                <th>Details</th>
                <th>Date & Time</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="log" items="${auditLogs}">
                <tr>
                    <td>${log.username}</td>
                    <td>${log.action}</td>
                    <td>
                        <c:choose>
                            <c:when test="${log.outcome == 'SUCCESS'}">
                                <span class="badge bg-success">${log.outcome}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bg-danger">${log.outcome}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${log.details}</td>
                    <td>${log.formattedTimestamp}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

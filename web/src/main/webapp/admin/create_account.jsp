<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Create Account</title>
</head>
<body>
<h2>Create New Bank Account</h2>
<form method="post" action="${pageContext.request.contextPath}/admin/create-account">

    <label for="firstName">First Name:</label><br/>
    <input type="text" id="firstName" name="firstName" required/><br/><br/>

    <label for="lastName">Last Name:</label><br/>
    <input type="text" id="lastName" name="lastName" required/><br/><br/>

    <label for="lastName">Mobile Number:</label><br/>
    <input type="number" id="mobileNumber" name="mobileNumber" required/><br/><br/>

    <label for="accountNumber">Account Number:</label><br/>
    <input type="text" id="accountNumber" name="accountNumber"
           value="${nextAccountNumber}" readonly/><br/><br/> <!-- ✅ UPDATED -->

    <label for="balance">Initial Balance:</label><br/>
    <input type="number" step="0.01" id="balance" name="balance" required/><br/><br/>

    <label for="interestRate">Interest Rate (e.g., 0.03):</label><br/>
    <input type="number" step="0.0001" id="interestRate" name="interestRate"/><br/><br/>

    <label for="status">Status:</label><br/>
    <select name="status" id="status" required>
        <option value="ACTIVE">ACTIVE</option>
        <option value="INACTIVE">INACTIVE</option>
    </select><br/><br/>

    <label for="accountType">Account Type:</label><br/>
    <select name="accountType" id="accountType" required>
        <option value="SAVINGS">SAVINGS</option>
        <option value="CURRENT">CURRENT</option>
    </select><br/><br/>

    <label for="username">Customer Username:</label><br/>
    <input type="text" id="username" name="username" required/><br/><br/>

    <!-- ✅ NEW FIELD: Role -->
    <label for="role">User Role:</label><br/>
    <select name="role" id="role" required>
        <option value="CUSTOMER">CUSTOMER</option>
        <option value="STAFF">STAFF</option>
        <option value="ADMIN">ADMIN</option>
    </select><br/><br/>

    <button type="submit">Create Account</button>
</form>

<c:if test="${not empty message}">
    <p style="color: green">${message}</p>
</c:if>
<c:if test="${not empty error}">
    <p style="color: red">${error}</p>
</c:if>

</body>
</html>

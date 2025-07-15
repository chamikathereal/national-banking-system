<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Admin - Edit User Account</title>
</head>
<body>
<h2>Edit User & Account Details</h2>
<form method="post" action="${pageContext.request.contextPath}/admin/edit-user">
    <input type="hidden" name="accountNumber" value="${account.accountNumber}"/>
    <table>
        <tr>
            <td>Username:</td>
            <td><input type="text" name="username" value="${user.username}" readonly/></td>
        </tr>
        <tr>
            <td>First Name:</td>
            <td><input type="text" name="firstName" value="${user.firstName}" required/></td>
        </tr>
        <tr>
            <td>Last Name:</td>
            <td><input type="text" name="lastName" value="${user.lastName}" required/></td>
        </tr>
        <tr>
            <td>Mobile Number:</td>
            <td><input type="text" name="mobileNumber" value="${user.mobileNumber}" required/></td>
        </tr>
        <tr>
            <td>Status:</td>
            <td>
                <select name="status">
                    <option value="ACTIVE" ${account.status == 'ACTIVE' ? 'selected' : ''}>ACTIVE</option>
                    <option value="INACTIVE" ${account.status == 'INACTIVE' ? 'selected' : ''}>INACTIVE</option>
                </select>
            </td>
        </tr>
        <tr>
            <td>Type:</td>
            <td>
                <select name="accountType">
                    <option value="SAVINGS" ${account.accountType == 'SAVINGS' ? 'selected' : ''}>SAVINGS</option>
                    <option value="CURRENT" ${account.accountType == 'CURRENT' ? 'selected' : ''}>CURRENT</option>
                </select>
            </td>
        </tr>
        <tr>
            <td>Interest Rate:</td>
            <td><input type="text" name="interestRate" value="${account.interestRate}" required/></td>
        </tr>
    </table>
    <input type="submit" value="Update User & Account"/>
</form>
<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>
<c:if test="${not empty message}">
    <p style="color:green">${message}</p>
</c:if>
<a href="${pageContext.request.contextPath}/admin/user-accounts">Back to User List</a>
</body>
</html>

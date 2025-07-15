<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Edit Profile</title>
</head>
<body>
<h2>Edit Your Profile</h2>
<form method="post" action="${pageContext.request.contextPath}/user/edit-profile">
    <table>
        <tr>
            <td>Username:</td>
            <td><input type="text" name="username" value="${user.username}" readonly/></td>
        </tr>
        <tr>
            <td>First Name:</td>
            <td><input type="text" value="${user.firstName}" readonly/></td>
        </tr>
        <tr>
            <td>Last Name:</td>
            <td><input type="text" value="${user.lastName}" readonly/></td>
        </tr>
        <tr>
            <td>Mobile Number:</td>
            <td><input type="text" name="mobileNumber" value="${user.mobileNumber}" required/></td>
        </tr>
        <tr>
            <td>New Password:</td>
            <td><input type="password" name="password" required/></td>
        </tr>
        <tr>
            <td>Confirm Password:</td>
            <td><input type="password" name="confirmPassword" required/></td>
        </tr>
    </table>
    <input type="submit" value="Update Profile"/>
</form>
<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>
<c:if test="${not empty message}">
    <p style="color:green">${message}</p>
</c:if>
<a href="${pageContext.request.contextPath}/user/account-overview">Back to Overview</a>
</body>
</html>
<%--
  Created by IntelliJ IDEA.
  User: ASUS
  Date: 7/6/2025
  Time: 8:38 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login - National Banking System</title>
</head>
<body>
    <h2>Login to National Banking System</h2>
    <form method="post" action="${pageContext.request.contextPath}/login">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required/><br/><br/>

        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required/><br/><br/>

        <input type="submit" value="Login"/>
    </form>
    <c:if test="${not empty param.error}">
        <p style="color:red;">Invalid username or password. Please try again.</p>
    </c:if>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Parent Registration - Primary School Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<div class="container small">
    <h2>Parent Registration</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/auth" method="post">
        <input type="hidden" name="action" value="register"/>

        <label>Full Name</label>
        <input type="text" name="fullName" required/>

        <label>Email</label>
        <input type="email" name="email" required/>

        <label>Password</label>
        <input type="password" name="password" required/>

        <label>Confirm Password</label>
        <input type="password" name="confirmPassword" required/>

        <button type="submit">Register</button>
    </form>

    <p>Already have an account?
        <a href="${pageContext.request.contextPath}/auth?action=login">Login</a>
    </p>
</div>
</body>
</html>

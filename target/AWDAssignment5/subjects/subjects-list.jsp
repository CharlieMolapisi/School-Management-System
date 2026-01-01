<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Subjects - Primary School Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>

<div class="navbar">
    <span class="brand">Primary School Admin</span>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/students">Students</a>
        <a href="${pageContext.request.contextPath}/classes">Classes</a>
        <a href="${pageContext.request.contextPath}/teachers">Teachers</a>
        <a href="${pageContext.request.contextPath}/subjects">Subjects</a>
        <a href="${pageContext.request.contextPath}/auth?action=logout">Logout</a>
    </div>
</div>

<div class="container">
    <h2>Subjects</h2>

    <form class="inline-form" method="get" action="${pageContext.request.contextPath}/subjects">
        <input type="hidden" name="action" value="search"/>
        <input type="text" name="q" placeholder="Search by subject name or code" value="${search}"/>
        <button type="submit">Search</button>
    </form>

    <table>
        <thead>
        <tr>
            <th>Code</th>
            <th>Name</th>
            <th>Description</th>
            <th>Active</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="s" items="${subjects}">
            <tr>
                <td>${s.code}</td>
                <td>${s.name}</td>
                <td>${s.description}</td>
                <td>
                    <c:choose>
                        <c:when test="${s.active}">
                            <span class="badge badge-success">Active</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge badge-danger">Inactive</span>
                        </c:otherwise>
                    </c:choose>
                </td>

            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>

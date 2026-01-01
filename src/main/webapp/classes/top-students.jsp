<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Top Students - Primary School Admin</title>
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
    <h2>Top 5 Students for ${cls.name}</h2>

    <c:if test="${empty topStudents}">
        <p>No grades available for this class yet.</p>
    </c:if>

    <c:if test="${not empty topStudents}">
        <table>
            <thead>
            <tr>
                <th>Rank</th>
                <th>Name</th>
                <th>Birth Cert</th>
                <th>Average %</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="s" items="${topStudents}" varStatus="status">
                <tr>
                    <td>${status.index + 1}</td>
                    <td>${s.firstName} ${s.lastName}</td>
                    <td>${s.birthCertificateNo}</td>
                    <td>${s.overallAverage}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

    <p><a href="${pageContext.request.contextPath}/classes">Back to Classes</a></p>
</div>

</body>
</html>

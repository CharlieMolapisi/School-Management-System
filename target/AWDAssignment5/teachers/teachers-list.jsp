<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Teachers - Primary School Admin</title>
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
    <h2>Teachers</h2>

    <form class="inline-form" method="get" action="${pageContext.request.contextPath}/teachers">
        <input type="hidden" name="action" value="search"/>
        <input type="text" name="q" placeholder="Search by name, employee ID, specialization" value="${search}"/>
        <button type="submit">Search</button>
    </form>

    <table>
        <thead>
        <tr>
            <th>Employee ID</th>
            <th>Name</th>
            <th>Gender</th>
            <th>Contact</th>
            <th>Qualification</th>
            <th>Specialization</th>
            <th>Status</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="t" items="${teachers}">
            <tr>
                <td>${t.employeeId}</td>
                <td>${t.firstName} ${t.lastName}</td>
                <td>${t.gender}</td>
                <td>${t.contactNo}</td>
                <td>${t.qualification}</td>
                <td>${t.specialization}</td>
                <td>
                    <c:choose>
                        <c:when test="${t.status == 'Active'}">
                            <span class="badge badge-success">Active</span>
                        </c:when>
                        <c:when test="${t.status == 'On Leave'}">
                            <span class="badge badge-warning">On Leave</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge badge-danger">${t.status}</span>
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

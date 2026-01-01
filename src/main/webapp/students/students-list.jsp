<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Students - Primary School Admin</title>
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
    <h2>Students</h2>

    <form class="inline-form" method="get" action="${pageContext.request.contextPath}/students">
        <input type="hidden" name="action" value="search"/>
        <input type="text" name="q" placeholder="Search by name, BC No, guardian" value="${search}"/>
        <button type="submit">Search</button>
        <a class="btn-secondary" href="${pageContext.request.contextPath}/students?action=new">Add New</a>
    </form>

    <table>
        <thead>
        <tr>
            <th>Name</th>
            <th>Birth Cert</th>
            <th>Gender</th>
            <th>Class</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="s" items="${students}">
            <tr>
                <td>${s.firstName} ${s.lastName}</td>
                <td>${s.birthCertificateNo}</td>
                <td>${s.gender}</td>
                <td>${s.className}</td>
                <td>
                    <c:choose>
                        <c:when test="${s.status == 'Active'}">
                            <span class="badge badge-success">Active</span>
                        </c:when>
                        <c:when test="${s.status == 'Inactive'}">
                            <span class="badge badge-warning">Inactive</span>
                        </c:when>
                        <c:when test="${s.status == 'Graduated'}">
                            <span class="badge badge-info">Graduated</span>
                        </c:when>
                        <c:when test="${s.status == 'Transferred'}">
                            <span class="badge badge-danger">Transferred</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge badge-info">${s.status}</span>
                        </c:otherwise>
                    </c:choose>
                </td>

                <td>
                    <a class="table-action-link"
                       href="${pageContext.request.contextPath}/students?action=view&amp;id=${s.id}">View</a> |
                    <a class="table-action-link"
                       href="${pageContext.request.contextPath}/students?action=edit&amp;id=${s.id}">Edit</a> |
                    <a class="table-action-link"
                       href="${pageContext.request.contextPath}/students?action=delete&amp;id=${s.id}"
                       onclick="return confirm('Delete this student?');">Delete</a>
                </td>


            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>

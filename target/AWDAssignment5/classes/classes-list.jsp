<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Classes - Primary School Admin</title>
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
    <h2>Classes</h2>

    <form class="inline-form" method="get" action="${pageContext.request.contextPath}/classes">
        <input type="hidden" name="action" value="search"/>
        <input type="text" name="q" placeholder="Search by class name or year" value="${search}"/>
        <button type="submit">Search</button>
        <a class="btn-secondary" href="${pageContext.request.contextPath}/classes?action=new">Add New Class</a>
    </form>

    <table>
        <thead>
        <tr>
            <th>Name</th>
            <th>Grade</th>
            <th>Section</th>
            <th>Teacher</th>
            <th>Academic Year</th>
            <th>Active</th>
            <th>Top 5</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="cls" items="${classes}">
            <tr>
                <td>${cls.name}</td>
                <td>${cls.gradeLevel}</td>
                <td>${cls.section}</td>
                <td>${cls.teacherName}</td>
                <td>${cls.academicYear}</td>
                <td>
                    <c:choose>
                        <c:when test="${cls.active}">
                            <span class="badge badge-success">Active</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge badge-danger">Inactive</span>
                        </c:otherwise>
                    </c:choose>
                </td>

                <td>
                    <a href="${pageContext.request.contextPath}/classes?action=top&amp;classId=${cls.id}">
                        View Top Students
                    </a>
                </td>
                <td>
                    <a class="table-action-link"
                       href="${pageContext.request.contextPath}/classes?action=edit&amp;id=${cls.id}">Edit</a> |
                    <a class="table-action-link"
                       href="${pageContext.request.contextPath}/classes?action=delete&amp;id=${cls.id}"
                       onclick="return confirm('Delete this class?');">Delete</a>
                </td>

            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>

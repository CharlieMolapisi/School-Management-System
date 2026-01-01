<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Class Form - Primary School Admin</title>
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
    <h2>
        <c:choose>
            <c:when test="${cls.id > 0}">Edit Class</c:when>
            <c:otherwise>New Class</c:otherwise>
        </c:choose>
    </h2>

    <form action="${pageContext.request.contextPath}/classes" method="post">
        <input type="hidden" name="action" value="save"/>
        <input type="hidden" name="id" value="${cls.id}"/>

        <label>Class Name</label>
        <input type="text" name="name" value="${cls.name}" required/>

        <label>Grade Level</label>
        <input type="number" name="gradeLevel" value="${cls.gradeLevel}" required min="1"/>

        <label>Section</label>
        <input type="text" name="section" value="${cls.section}"/>

        <label>Teacher ID (optional)</label>
        <input type="number" name="teacherId" value="${cls.teacherId}"/>

        <label>Room Number</label>
        <input type="text" name="roomNumber" value="${cls.roomNumber}"/>

        <label>Capacity</label>
        <input type="number" name="capacity" value="${cls.capacity}" min="1"/>

        <label>Academic Year</label>
        <input type="text" name="academicYear" value="${cls.academicYear}" required/>

        <label>
            <input type="checkbox" name="active" <c:if test="${cls.active}">checked</c:if>/>
            Active
        </label>

        <button type="submit">Save</button>
        <a class="btn-secondary" href="${pageContext.request.contextPath}/classes">Cancel</a>
    </form>
</div>

</body>
</html>

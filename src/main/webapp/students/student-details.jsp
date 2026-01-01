<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Student Details - Primary School Admin</title>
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
    <h2>Student Details</h2>

    <p><strong>Name:</strong> ${student.firstName} ${student.lastName}</p>
    <p><strong>Birth Certificate No:</strong> ${student.birthCertificateNo}</p>
    <p><strong>Gender:</strong> ${student.gender}</p>
    <p><strong>Date of Birth:</strong> ${student.dob}</p>
    <p>
        <strong>Class:</strong>
        <c:if test="${not empty student.className}">
            <span class="tag-pill">${student.className}</span>
        </c:if>
        <c:if test="${empty student.className}">
            <span class="badge badge-warning">Not Assigned</span>
        </c:if>
    </p>

    <p>
        <strong>Status:</strong>
        <c:choose>
            <c:when test="${student.status == 'Active'}">
                <span class="badge badge-success">Active</span>
            </c:when>
            <c:when test="${student.status == 'Inactive'}">
                <span class="badge badge-warning">Inactive</span>
            </c:when>
            <c:when test="${student.status == 'Graduated'}">
                <span class="badge badge-info">Graduated</span>
            </c:when>
            <c:when test="${student.status == 'Transferred'}">
                <span class="badge badge-danger">Transferred</span>
            </c:when>
            <c:otherwise>
                <span class="badge badge-info">${student.status}</span>
            </c:otherwise>
        </c:choose>
    </p>

    <p><strong>Guardian:</strong> ${student.guardianName} (${student.guardianContactNo})</p>
    <p><strong>Guardian Email:</strong> ${student.guardianEmail}</p>
    <p><strong>Notes:</strong> ${student.notes}</p>

    <h3>Enrol / Change Class</h3>
    <form action="${pageContext.request.contextPath}/students" method="post">
        <input type="hidden" name="action" value="enrol"/>
        <input type="hidden" name="studentId" value="${student.id}"/>

        <label>Select Class</label>
        <select name="classId">
            <c:forEach var="cls" items="${classes}">
                <option value="${cls.id}" <c:if test="${student.classId==cls.id}">selected</c:if>>
                        ${cls.name}
                </option>
            </c:forEach>
        </select>
        <button type="submit">Update Class</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/grades?action=viewStudent&amp;studentId=${student.id}">
            View Grades &amp; Progress
        </a>
    </p>

    <p><a href="${pageContext.request.contextPath}/students">Back to list</a></p>
</div>
</body>
</html>

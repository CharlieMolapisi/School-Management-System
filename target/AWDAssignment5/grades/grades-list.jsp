<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Student Grades - Primary School Admin</title>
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
    <h2>Grades for ${student.firstName} ${student.lastName}</h2>

    <p><strong>Class:</strong> ${student.className}</p>
    <p><strong>Birth Certificate:</strong> ${student.birthCertificateNo}</p>

    <p>
        <a href="${pageContext.request.contextPath}/grades?action=new">Add New Grade</a> |
        <a href="${pageContext.request.contextPath}/students?action=view&amp;id=${student.id}">
            Back to Student
        </a>
    </p>

    <c:if test="${empty grades}">
        <p>No grades recorded yet.</p>
    </c:if>

    <c:if test="${not empty grades}">
        <table>
            <thead>
            <tr>
                <th>Date</th>
                <th>Subject</th>
                <th>Assessment</th>
                <th>Type</th>
                <th>Marks</th>
                <th>Total</th>
                <th>Percentage</th>
                <th>Grade</th>
                <th>Remarks</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="g" items="${grades}">
                <tr>
                    <td>${g.assessmentDate}</td>
                    <td>${g.subjectName}</td>
                    <td>${g.assessmentName}</td>
                    <td>${g.assessmentType}</td>
                    <td>${g.marksObtained}</td>
                    <td>${g.totalMarks}</td>
                    <td>${g.percentage}</td>
                    <td>
                        <c:choose>
                            <c:when test="${g.grade == 'A'}">
                                <span class="badge badge-success">A</span>
                            </c:when>
                            <c:when test="${g.grade == 'B'}">
                                <span class="badge badge-info">B</span>
                            </c:when>
                            <c:when test="${g.grade == 'C'}">
                                <span class="badge badge-warning">C</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge badge-danger">${g.grade}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>

                    <td>${g.remarks}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>
</div>

</body>
</html>

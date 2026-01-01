<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Add Grade - Primary School Admin</title>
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
    <h2>Add Grade / Assessment</h2>

    <form action="${pageContext.request.contextPath}/grades" method="post">
        <input type="hidden" name="action" value="save"/>

        <label>Student</label>
        <select name="studentId" required>
            <c:forEach var="s" items="${students}">
                <option value="${s.id}">
                        ${s.firstName} ${s.lastName} (${s.birthCertificateNo})
                </option>
            </c:forEach>
        </select>

        <label>Subject</label>
        <select name="subjectId" required>
            <c:forEach var="sub" items="${subjects}">
                <option value="${sub.id}">${sub.name}</option>
            </c:forEach>
        </select>

        <label>Class</label>
        <select name="classId" required>
            <c:forEach var="cls" items="${classes}">
                <option value="${cls.id}">${cls.name}</option>
            </c:forEach>
        </select>

        <label>Assessment Type</label>
        <select name="assessmentType" required>
            <option value="Quiz">Quiz</option>
            <option value="Test">Test</option>
            <option value="Exam">Exam</option>
            <option value="Assignment">Assignment</option>
            <option value="Project">Project</option>
        </select>

        <label>Assessment Name</label>
        <input type="text" name="assessmentName" required/>

        <label>Marks Obtained</label>
        <input type="number" step="0.01" name="marksObtained" required/>

        <label>Total Marks</label>
        <input type="number" step="0.01" name="totalMarks" required/>

        <label>Grade</label>
        <input type="text" name="grade" maxlength="2"/>

        <label>Assessment Date</label>
        <input type="date" name="assessmentDate" required/>

        <label>Remarks</label>
        <textarea name="remarks"></textarea>

        <button type="submit">Save Grade</button>
    </form>
</div>

</body>
</html>

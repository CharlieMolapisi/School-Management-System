<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Student Form - Primary School Admin</title>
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
            <c:when test="${student.id > 0}">Edit Student</c:when>
            <c:otherwise>New Student</c:otherwise>
        </c:choose>
    </h2>

    <form action="${pageContext.request.contextPath}/students" method="post">
        <input type="hidden" name="action" value="save"/>
        <input type="hidden" name="id" value="${student.id}"/>

        <label>First Name</label>
        <input type="text" name="firstName" value="${student.firstName}" required/>

        <label>Last Name</label>
        <input type="text" name="lastName" value="${student.lastName}" required/>

        <label>Birth Certificate No</label>
        <input type="text" name="birthCertificateNo" value="${student.birthCertificateNo}" required/>

        <label>Gender</label>
        <select name="gender" required>
            <option value="">Select</option>
            <option value="Male"   <c:if test="${student.gender=='Male'}">selected</c:if>>Male</option>
            <option value="Female" <c:if test="${student.gender=='Female'}">selected</c:if>>Female</option>
            <option value="Other"  <c:if test="${student.gender=='Other'}">selected</c:if>>Other</option>
        </select>

        <label>Date of Birth</label>
        <input type="date" name="dob" value="${student.dob}" required/>

        <label>Address</label>
        <textarea name="address">${student.address}</textarea>

        <label>Guardian Name</label>
        <input type="text" name="guardianName" value="${student.guardianName}" required/>

        <label>Guardian Contact No</label>
        <input type="text" name="guardianContactNo" value="${student.guardianContactNo}" required/>

        <label>Guardian Email</label>
        <input type="email" name="guardianEmail" value="${student.guardianEmail}"/>

        <label>Status</label>
        <select name="status">
            <option value="Active"      <c:if test="${student.status=='Active'}">selected</c:if>>Active</option>
            <option value="Inactive"    <c:if test="${student.status=='Inactive'}">selected</c:if>>Inactive</option>
            <option value="Graduated"   <c:if test="${student.status=='Graduated'}">selected</c:if>>Graduated</option>
            <option value="Transferred" <c:if test="${student.status=='Transferred'}">selected</c:if>>Transferred</option>
        </select>

        <label>Class</label>
        <select name="classId">
            <option value="">-- Not Assigned --</option>
            <c:forEach var="cls" items="${classes}">
                <option value="${cls.id}" <c:if test="${student.classId==cls.id}">selected</c:if>>
                        ${cls.name}
                </option>
            </c:forEach>
        </select>

        <label>Notes</label>
        <textarea name="notes">${student.notes}</textarea>

        <button type="submit">Save</button>
        <a class="btn-secondary" href="${pageContext.request.contextPath}/students">Cancel</a>
    </form>
</div>
</body>
</html>

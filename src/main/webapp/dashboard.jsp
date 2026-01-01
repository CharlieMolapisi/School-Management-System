<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<html>
<head>
    <title>Dashboard - Primary School Admin</title>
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
    <h2>School Overview</h2>

    <!-- KPI Cards -->
    <div class="cards">
        <div class="card">
            <h3>Total Students</h3>
            <p>${totalStudents}</p>
            <small class="text-muted">All registered students</small>
        </div>
        <div class="card">
            <h3>Total Classes</h3>
            <p>${totalClasses}</p>
            <small class="text-muted">Active classes / grades</small>
        </div>
        <div class="card">
            <h3>Total Teachers</h3>
            <p>${totalTeachers}</p>
            <small class="text-muted">Teachers on record</small>
        </div>
        <div class="card">
            <h3>Total Subjects</h3>
            <p>${totalSubjects}</p>
            <small class="text-muted">Subjects taught</small>
        </div>
        <div class="card">
            <h3>Active Enrolments</h3>
            <p>${activeEnrollments}</p>
            <small class="text-muted">Students currently enrolled in classes</small>
        </div>
    </div>

    <!-- Quick Actions -->
    <h3>Quick Actions</h3>
    <form class="inline-form" method="get" action="${pageContext.request.contextPath}/students">
        <input type="hidden" name="action" value="search"/>
        <input type="text" name="q" placeholder="Quick search student by name, BC No, guardian">
        <button type="submit">Search Student</button>
        <a class="btn-secondary" href="${pageContext.request.contextPath}/students?action=new">
            + Register New Student
        </a>
    </form>

    <!-- Two-column layout: recent students & top students -->
    <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(320px, 1fr)); gap: 1.5rem; margin-top: 1.5rem;">

        <!-- Recent Students -->
        <div>
            <h3>Recently Registered Students</h3>
            <c:if test="${empty recentStudents}">
                <p>No recent students found.</p>
            </c:if>
            <c:if test="${not empty recentStudents}">
                <table>
                    <thead>
                    <tr>
                        <th>Name</th>
                        <th>Birth Cert</th>
                        <th>Class</th>
                        <th>Registered</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="s" items="${recentStudents}">
                        <tr>
                            <td>
                                <a href="${pageContext.request.contextPath}/students?action=view&amp;id=${s.id}">
                                        ${s.firstName} ${s.lastName}
                                </a>
                            </td>
                            <td>${s.birthCertificateNo}</td>
                            <td>${s.className}</td>
                            <td>${s.registrationDate}</td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </div>

        <!-- Top Students Overall -->
        <div>
            <h3>Top 5 Students Overall</h3>
            <c:if test="${empty topStudentsOverall}">
                <p>No grade data available yet.</p>
            </c:if>
            <c:if test="${not empty topStudentsOverall}">
                <table>
                    <thead>
                    <tr>
                        <th>Rank</th>
                        <th>Name</th>
                        <th>Class</th>
                        <th>Average %</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="s" items="${topStudentsOverall}" varStatus="status">
                        <tr>
                            <td>${status.index + 1}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/grades?action=viewStudent&amp;studentId=${s.id}">
                                        ${s.firstName} ${s.lastName}
                                </a>
                            </td>
                            <td>${s.className}</td>
                            <td>${s.overallAverage}</td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </div>
    </div>

    <!-- Navigation shortcuts -->
    <h3 style="margin-top: 2rem;">Management Shortcuts</h3>
    <div class="cards">
        <a class="card" href="${pageContext.request.contextPath}/students">
            <h3>Manage Students</h3>
            <p style="font-size: 1rem;">View, edit, enrol and search students.</p>
        </a>
        <a class="card" href="${pageContext.request.contextPath}/classes">
            <h3>Manage Classes</h3>
            <p style="font-size: 1rem;">Add classes, view class lists and top students.</p>
        </a>
        <a class="card" href="${pageContext.request.contextPath}/teachers">
            <h3>Manage Teachers</h3>
            <p style="font-size: 1rem;">View teacher details and assignments.</p>
        </a>
        <a class="card" href="${pageContext.request.contextPath}/subjects">
            <h3>Manage Subjects</h3>
            <p style="font-size: 1rem;">Review subjects offered by the school.</p>
        </a>
        <a class="card" href="${pageContext.request.contextPath}/grades?action=new">
            <h3>Record Grades</h3>
            <p style="font-size: 1rem;">Capture new assessments and marks.</p>
        </a>
    </div>

</div>

</body>
</html>

package com.example.awdassignment5.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.example.awdassignment5.model.BEANS.Student;
import com.example.awdassignment5.model.DAO.DashboardDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "DashboardControllerServlet", urlPatterns = {"/dashboard"})
public class DashboardControllerServlet extends HttpServlet {

    private DashboardDAO dashboardDAO;

    @Override
    public void init() throws ServletException {
        dashboardDAO = new DashboardDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // KPI cards
            int totalStudents     = dashboardDAO.getTotalStudents();
            int totalTeachers     = dashboardDAO.getTotalTeachers();
            int totalClasses      = dashboardDAO.getTotalClasses();
            int totalSubjects     = dashboardDAO.getTotalSubjects();
            int activeEnrollments = dashboardDAO.getActiveEnrollments();

            // Recent activity
            List<Student> recentStudents   = dashboardDAO.getRecentStudents(5);
            List<Student> topStudentsOverall = dashboardDAO.getTopStudentsOverall(5);

            request.setAttribute("totalStudents", totalStudents);
            request.setAttribute("totalTeachers", totalTeachers);
            request.setAttribute("totalClasses", totalClasses);
            request.setAttribute("totalSubjects", totalSubjects);
            request.setAttribute("activeEnrollments", activeEnrollments);

            request.setAttribute("recentStudents", recentStudents);
            request.setAttribute("topStudentsOverall", topStudentsOverall);

            getServletContext()
                    .getRequestDispatcher("/dashboard.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Error loading dashboard data", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        // For now just redirect POST -> GET
        doGet(request, response);
    }
}

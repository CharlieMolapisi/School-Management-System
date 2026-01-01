package com.example.awdassignment5.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.awdassignment5.model.BEANS.Grade;
import com.example.awdassignment5.model.DAO.ClassDAO;
import com.example.awdassignment5.model.DAO.GradeDAO;
import com.example.awdassignment5.model.DAO.StudentDAO;
import com.example.awdassignment5.model.DAO.SubjectDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

@WebServlet(name = "GradeControllerServlet", urlPatterns = {"/grades"})
public class GradeControllerServlet extends HttpServlet {

    private GradeDAO gradeDAO;
    private StudentDAO studentDAO;
    private SubjectDAO subjectDAO;
    private ClassDAO classDAO;

    @Override
    public void init() {
        gradeDAO = new GradeDAO();
        studentDAO = new StudentDAO();
        subjectDAO = new SubjectDAO();
        classDAO = new ClassDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    showForm(req, resp);
                    break;
                case "viewStudent":
                    viewStudentGrades(req, resp);
                    break;
                default:
                    resp.sendRedirect(req.getContextPath() + "/dashboard");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("save".equals(action)) {
            try {
                saveGrade(req, resp);
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        } else {
            resp.sendRedirect(req.getContextPath() + "/dashboard");
        }
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        req.setAttribute("students", studentDAO.findAll());
        req.setAttribute("subjects", subjectDAO.findAll());
        req.setAttribute("classes", classDAO.findAll());
        req.getRequestDispatcher("/grades/grade-form.jsp").forward(req, resp);
    }

    private void saveGrade(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException {

        Grade g = new Grade();
        g.setStudentId(Integer.parseInt(req.getParameter("studentId")));
        g.setSubjectId(Integer.parseInt(req.getParameter("subjectId")));
        g.setClassId(Integer.parseInt(req.getParameter("classId")));
        g.setAssessmentType(req.getParameter("assessmentType"));
        g.setAssessmentName(req.getParameter("assessmentName"));
        g.setMarksObtained(Double.parseDouble(req.getParameter("marksObtained")));
        g.setTotalMarks(Double.parseDouble(req.getParameter("totalMarks")));
        g.setGrade(req.getParameter("grade"));
        g.setAssessmentDate(LocalDate.parse(req.getParameter("assessmentDate")));
        g.setRemarks(req.getParameter("remarks"));

        gradeDAO.insertGrade(g);
        resp.sendRedirect(req.getContextPath() + "/grades?action=viewStudent&studentId=" + g.getStudentId());
    }

    private void viewStudentGrades(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {

        int studentId = Integer.parseInt(req.getParameter("studentId"));
        req.setAttribute("student", studentDAO.findById(studentId));
        req.setAttribute("grades", gradeDAO.findByStudent(studentId));
        req.getRequestDispatcher("/grades/grades-list.jsp").forward(req, resp);
    }
}

package com.example.awdassignment5.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.awdassignment5.model.BEANS.SchoolClass;
import com.example.awdassignment5.model.BEANS.Student;
import com.example.awdassignment5.model.DAO.ClassDAO;
import com.example.awdassignment5.model.DAO.EnrollmentDAO;
import com.example.awdassignment5.model.DAO.StudentDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(name = "StudentControllerServlet", urlPatterns = {"/students"})
public class StudentControllerServlet extends HttpServlet {

    private StudentDAO studentDAO;
    private ClassDAO classDAO;
    private EnrollmentDAO enrollmentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
        classDAO = new ClassDAO();
        enrollmentDAO = new EnrollmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    showForm(req, resp, new Student());
                    break;
                case "edit":
                    editForm(req, resp);
                    break;
                case "view":
                    viewDetails(req, resp);
                    break;
                case "delete":
                    deleteStudent(req, resp);
                    break;
                case "search":
                    search(req, resp);
                    break;
                default:
                    list(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "save";

        try {
            switch (action) {
                case "save":
                    saveStudent(req, resp);
                    break;
                case "enrol":
                    enrolStudent(req, resp);
                    break;
                default:
                    resp.sendRedirect(req.getContextPath() + "/students");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        List<Student> students = studentDAO.findAll();
        req.setAttribute("students", students);
        req.getRequestDispatcher("/students/students-list.jsp").forward(req, resp);
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Student student)
            throws SQLException, ServletException, IOException {
        req.setAttribute("student", student);
        req.setAttribute("classes", classDAO.findAll());
        req.getRequestDispatcher("/students/student-form.jsp").forward(req, resp);
    }

    private void editForm(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Student s = studentDAO.findById(id);
        showForm(req, resp, s);
    }

    private void viewDetails(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Student s = studentDAO.findById(id);
        req.setAttribute("student", s);
        req.setAttribute("classes", classDAO.findAll());
        req.getRequestDispatcher("/students/student-details.jsp").forward(req, resp);
    }

    private void deleteStudent(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        studentDAO.delete(id);
        resp.sendRedirect(req.getContextPath() + "/students");
    }

    private void search(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        String q = req.getParameter("q");
        List<Student> results = studentDAO.search(q);
        req.setAttribute("students", results);
        req.setAttribute("search", q);
        req.getRequestDispatcher("/students/students-list.jsp").forward(req, resp);
    }

    private void saveStudent(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException, ServletException {

        String idStr = req.getParameter("id");
        Student s = new Student();

        if (idStr != null && !idStr.isBlank()) {
            s.setId(Integer.parseInt(idStr));
        }

        s.setFirstName(req.getParameter("firstName"));
        s.setLastName(req.getParameter("lastName"));
        s.setBirthCertificateNo(req.getParameter("birthCertificateNo"));
        s.setGender(req.getParameter("gender"));
        s.setDob(LocalDate.parse(req.getParameter("dob")));
        s.setAddress(req.getParameter("address"));
        s.setGuardianName(req.getParameter("guardianName"));
        s.setGuardianContactNo(req.getParameter("guardianContactNo"));
        s.setGuardianEmail(req.getParameter("guardianEmail"));
        s.setStatus(req.getParameter("status"));
        s.setNotes(req.getParameter("notes"));

        String classIdStr = req.getParameter("classId");
        if (classIdStr != null && !classIdStr.isBlank()) {
            s.setClassId(Integer.parseInt(classIdStr));
        }

        if (s.getId() > 0) {
            studentDAO.update(s);
        } else {
            s.setRegistrationDate(LocalDate.now());
            studentDAO.insert(s);
        }

        resp.sendRedirect(req.getContextPath() + "/students");
    }

    private void enrolStudent(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException {

        int studentId = Integer.parseInt(req.getParameter("studentId"));
        int classId = Integer.parseInt(req.getParameter("classId"));

        SchoolClass cls = classDAO.findById(classId);
        String year = (cls != null) ? cls.getAcademicYear() : "2024-2025";

        enrollmentDAO.enrolStudent(studentId, classId, year);

        Student s = studentDAO.findById(studentId);
        if (s != null) {
            s.setClassId(classId);
            studentDAO.update(s);
        }

        resp.sendRedirect(req.getContextPath() + "/students?action=view&id=" + studentId);
    }
}


package com.example.awdassignment5.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.awdassignment5.model.BEANS.SchoolClass;
import com.example.awdassignment5.model.DAO.ClassDAO;
import com.example.awdassignment5.model.DAO.StudentDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "ClassControllerServlet", urlPatterns = {"/classes"})
public class ClassControllerServlet extends HttpServlet {

    private ClassDAO classDAO;
    private StudentDAO studentDAO;

    @Override
    public void init() {
        classDAO = new ClassDAO();
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    showForm(req, resp, new SchoolClass());
                    break;
                case "edit":
                    editForm(req, resp);
                    break;
                case "delete":
                    deleteClass(req, resp);
                    break;
                case "search":
                    search(req, resp);
                    break;
                case "top":
                    showTopStudents(req, resp);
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
            if ("save".equals(action)) saveClass(req, resp);
            else resp.sendRedirect(req.getContextPath() + "/classes");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        List<SchoolClass> classes = classDAO.findAll();
        req.setAttribute("classes", classes);
        req.getRequestDispatcher("/classes/classes-list.jsp").forward(req, resp);
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, SchoolClass cls)
            throws ServletException, IOException {
        req.setAttribute("cls", cls);
        req.getRequestDispatcher("/classes/class-form.jsp").forward(req, resp);
    }

    private void editForm(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        SchoolClass cls = classDAO.findById(id);
        showForm(req, resp, cls);
    }

    private void deleteClass(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        classDAO.delete(id);
        resp.sendRedirect(req.getContextPath() + "/classes");
    }

    private void search(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        String q = req.getParameter("q");
        List<SchoolClass> results = classDAO.search(q);
        req.setAttribute("classes", results);
        req.setAttribute("search", q);
        req.getRequestDispatcher("/classes/classes-list.jsp").forward(req, resp);
    }

    private void saveClass(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, IOException {

        String idStr = req.getParameter("id");
        SchoolClass c = new SchoolClass();
        if (idStr != null && !idStr.isBlank()) c.setId(Integer.parseInt(idStr));

        c.setName(req.getParameter("name"));
        c.setGradeLevel(Integer.parseInt(req.getParameter("gradeLevel")));
        c.setSection(req.getParameter("section"));
        String teacherIdStr = req.getParameter("teacherId");
        if (teacherIdStr != null && !teacherIdStr.isBlank())
            c.setTeacherId(Integer.parseInt(teacherIdStr));
        c.setRoomNumber(req.getParameter("roomNumber"));
        c.setCapacity(Integer.parseInt(req.getParameter("capacity")));
        c.setAcademicYear(req.getParameter("academicYear"));
        c.setActive("on".equals(req.getParameter("active")));

        if (c.getId() > 0) classDAO.update(c);
        else classDAO.insert(c);

        resp.sendRedirect(req.getContextPath() + "/classes");
    }

    private void showTopStudents(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        int classId = Integer.parseInt(req.getParameter("classId"));
        req.setAttribute("topStudents", studentDAO.findTop5ByClass(classId));
        req.setAttribute("cls", classDAO.findById(classId));
        req.getRequestDispatcher("/classes/top-students.jsp").forward(req, resp);
    }
}


package com.example.awdassignment5.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.awdassignment5.model.BEANS.Teacher;
import com.example.awdassignment5.model.DAO.TeacherDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "TeacherControllerServlet", urlPatterns = {"/teachers"})
public class TeacherControllerServlet extends HttpServlet {

    private TeacherDAO teacherDAO;

    @Override
    public void init() {
        teacherDAO = new TeacherDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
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

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        List<Teacher> teachers = teacherDAO.findAll();
        req.setAttribute("teachers", teachers);
        req.getRequestDispatcher("/teachers/teachers-list.jsp").forward(req, resp);
    }

    private void search(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        String q = req.getParameter("q");
        List<Teacher> results = teacherDAO.search(q);
        req.setAttribute("teachers", results);
        req.setAttribute("search", q);
        req.getRequestDispatcher("/teachers/teachers-list.jsp").forward(req, resp);
    }
}


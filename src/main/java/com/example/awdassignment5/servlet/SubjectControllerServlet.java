package com.example.awdassignment5.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.awdassignment5.model.BEANS.Subject;
import com.example.awdassignment5.model.DAO.SubjectDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "SubjectControllerServlet", urlPatterns = {"/subjects"})
public class SubjectControllerServlet extends HttpServlet {

    private SubjectDAO subjectDAO;

    @Override
    public void init() {
        subjectDAO = new SubjectDAO();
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
        List<Subject> subjects = subjectDAO.findAll();
        req.setAttribute("subjects", subjects);
        req.getRequestDispatcher("/subjects/subjects-list.jsp").forward(req, resp);
    }

    private void search(HttpServletRequest req, HttpServletResponse resp)
            throws SQLException, ServletException, IOException {
        String q = req.getParameter("q");
        List<Subject> results = subjectDAO.search(q);
        req.setAttribute("subjects", results);
        req.setAttribute("search", q);
        req.getRequestDispatcher("/subjects/subjects-list.jsp").forward(req, resp);
    }
}

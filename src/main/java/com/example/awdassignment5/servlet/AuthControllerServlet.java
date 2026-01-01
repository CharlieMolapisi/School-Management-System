package com.example.awdassignment5.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.example.awdassignment5.model.BEANS.User;
import com.example.awdassignment5.model.DAO.UserDAO;
import com.example.awdassignment5.util.CookieUtil;
import com.example.awdassignment5.util.PasswordUtil;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "AuthControllerServlet", urlPatterns = {"/auth"})
public class AuthControllerServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "login";

        switch (action) {
            case "register":
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                break;
            case "logout":
                HttpSession session = req.getSession(false);
                if (session != null) session.invalidate();
                CookieUtil.deleteCookie(resp, "REMEMBER_ME");
                resp.sendRedirect(req.getContextPath() + "/auth?action=login");
                break;
            default:
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("login".equals(action)) {
            handleLogin(req, resp);
        } else if ("register".equals(action)) {
            handleRegister(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/auth?action=login");
        }
    }

    private void handleLogin(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember");

        try {
            User user = userDAO.findByEmail(email);
            if (user != null && PasswordUtil.checkPassword(password, user.getPasswordHash())) {

                HttpSession session = req.getSession(true);
                session.setAttribute("currentUser", user);

                userDAO.updateLastLogin(user.getId());

                if ("on".equals(remember)) {
                    CookieUtil.addCookie(resp, "REMEMBER_ME", email, 7 * 24 * 60 * 60);
                }

                resp.sendRedirect(req.getContextPath() + "/dashboard");
            } else {
                req.setAttribute("error", "Invalid email or password");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String fullName = req.getParameter("fullName");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirmPassword");

        if (fullName == null || email == null || password == null ||
                !password.equals(confirm)) {
            req.setAttribute("error", "Invalid data or passwords do not match");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        try {
            boolean created = userDAO.createParentUser(fullName, email, password);
            if (created) {
                req.setAttribute("message", "Registration successful. Please login.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            } else {
                req.setAttribute("error", "Failed to register user.");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            req.setAttribute("error", "Email already in use or database error.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }
    }
}


package com.example.awdassignment5.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.example.awdassignment5.model.BEANS.User;
import com.example.awdassignment5.model.DAO.UserDAO;
import com.example.awdassignment5.util.CookieUtil;

import java.io.IOException;
import java.sql.SQLException;

@WebFilter(
        filterName = "AuthFilter",
        urlPatterns = {
                "/dashboard",
                "/students", "/students/*",
                "/classes", "/classes/*",
                "/teachers", "/teachers/*",
                "/subjects", "/subjects/*",
                "/grades", "/grades/*"
        }
)
public class AuthFilter implements Filter {

    private UserDAO userDAO;

    @Override
    public void init(FilterConfig filterConfig) {
        userDAO = new UserDAO();
    }

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req  = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        User currentUser = (session != null)
                ? (User) session.getAttribute("currentUser")
                : null;

        // If already logged in, continue
        if (currentUser != null) {
            chain.doFilter(request, response);
            return;
        }

        // Try remember-me cookie
        Cookie rememberCookie = CookieUtil.getCookie(req, "REMEMBER_ME");
        if (rememberCookie != null) {
            String email = rememberCookie.getValue();
            try {
                User rememberedUser = userDAO.findByEmail(email);
                if (rememberedUser != null && rememberedUser.isActive()) {
                    HttpSession newSession = req.getSession(true);
                    newSession.setAttribute("currentUser", rememberedUser);
                    chain.doFilter(request, response);
                    return;
                }
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }

        // Not authenticated – redirect to login
        resp.sendRedirect(req.getContextPath() + "/auth?action=login");
    }

    @Override
    public void destroy() {
        // nothing special
    }
}



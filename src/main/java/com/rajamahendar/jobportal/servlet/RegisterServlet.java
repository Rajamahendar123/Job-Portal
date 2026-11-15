package com.rajamahendar.jobportal.servlet;

import static com.rajamahendar.jobportal.util.Validation.clean;

import com.rajamahendar.jobportal.dao.UserDAO;
import com.rajamahendar.jobportal.model.User;
import com.rajamahendar.jobportal.util.Validation;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = clean(req.getParameter("name"));
        String email = clean(req.getParameter("email")).toLowerCase();
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");
        String role = clean(req.getParameter("role"));

        List<String> errors = new ArrayList<>();
        if (!Validation.lengthBetween(name, 2, 100)) {
            errors.add("Enter your name (2 to 100 characters).");
        }
        if (!Validation.isEmail(email)) {
            errors.add("Enter a valid email address.");
        }
        if (password.length() < 8 || password.length() > 100) {
            errors.add("Password must be 8 to 100 characters.");
        }
        if (!User.SEEKER.equals(role) && !User.RECRUITER.equals(role)) {
            errors.add("Choose whether you are a job seeker or a recruiter.");
        }

        try {
            if (errors.isEmpty() && !userDAO.register(name, email, password, role)) {
                errors.add("That email is already registered. Try logging in.");
            }
        } catch (SQLException e) {
            throw new ServletException("Could not register user", e);
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("name", name);
            req.setAttribute("email", email);
            req.setAttribute("role", role);
            req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
            return;
        }
        req.getSession().setAttribute("flash", "Account created. Please log in.");
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}

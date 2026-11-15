package com.rajamahendar.jobportal.servlet;

import static com.rajamahendar.jobportal.util.Validation.clean;

import com.rajamahendar.jobportal.dao.UserDAO;
import com.rajamahendar.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = clean(req.getParameter("email"));
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");

        User user;
        try {
            user = userDAO.authenticate(email, password);
        } catch (SQLException e) {
            throw new ServletException("Could not check login", e);
        }

        if (user == null) {
            req.setAttribute("error", "Invalid email or password.");
            req.setAttribute("email", email);
            req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession(true);
        req.changeSessionId();                       // new session id after login (prevents session fixation)
        session.setAttribute("user", user);

        String target = user.isRecruiter() ? "/recruiter/jobs" : "/jobs";
        resp.sendRedirect(req.getContextPath() + target);
    }
}

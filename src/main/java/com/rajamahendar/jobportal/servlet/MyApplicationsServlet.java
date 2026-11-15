package com.rajamahendar.jobportal.servlet;

import com.rajamahendar.jobportal.dao.ApplicationDAO;
import com.rajamahendar.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/seeker/applications")
public class MyApplicationsServlet extends HttpServlet {

    private final ApplicationDAO applicationDAO = new ApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            req.setAttribute("applications", applicationDAO.findBySeeker(user.getId()));
        } catch (SQLException e) {
            throw new ServletException("Could not load applications", e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/applications.jsp").forward(req, resp);
    }
}

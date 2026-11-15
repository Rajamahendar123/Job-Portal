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

@WebServlet("/seeker/apply")
public class ApplyServlet extends HttpServlet {

    private final ApplicationDAO applicationDAO = new ApplicationDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int jobId;
        try {
            jobId = Integer.parseInt(req.getParameter("jobId"));
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid job");
            return;
        }

        try {
            boolean applied = applicationDAO.apply(jobId, user.getId());
            req.getSession().setAttribute("flash", applied
                    ? "Application submitted."
                    : "You have already applied to this job, or it no longer exists.");
        } catch (SQLException e) {
            throw new ServletException("Could not save application", e);
        }
        resp.sendRedirect(req.getContextPath() + "/seeker/applications");
    }
}

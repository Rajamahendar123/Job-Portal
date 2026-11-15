package com.rajamahendar.jobportal.servlet;

import com.rajamahendar.jobportal.dao.JobDAO;
import com.rajamahendar.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** GET lists the recruiter's jobs; POST (to /recruiter/jobs) deletes one of them. */
@WebServlet("/recruiter/jobs")
public class RecruiterJobsServlet extends HttpServlet {

    private final JobDAO jobDAO = new JobDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            req.setAttribute("jobs", jobDAO.findByRecruiter(user.getId()));
        } catch (SQLException e) {
            throw new ServletException("Could not load jobs", e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/recruiter-jobs.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            int jobId = Integer.parseInt(req.getParameter("jobId"));
            boolean deleted = jobDAO.delete(jobId, user.getId());
            req.getSession().setAttribute("flash", deleted ? "Job deleted." : "Job not found.");
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid job");
            return;
        } catch (SQLException e) {
            throw new ServletException("Could not delete job", e);
        }
        resp.sendRedirect(req.getContextPath() + "/recruiter/jobs");
    }
}

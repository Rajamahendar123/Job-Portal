package com.rajamahendar.jobportal.servlet;

import com.rajamahendar.jobportal.dao.ApplicationDAO;
import com.rajamahendar.jobportal.dao.JobDAO;
import com.rajamahendar.jobportal.model.Application;
import com.rajamahendar.jobportal.model.Job;
import com.rajamahendar.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** Recruiter view of the people who applied to one of their jobs, with status updates. */
@WebServlet("/recruiter/applicants")
public class ApplicantsServlet extends HttpServlet {

    private final JobDAO jobDAO = new JobDAO();
    private final ApplicationDAO applicationDAO = new ApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            int jobId = Integer.parseInt(req.getParameter("jobId"));
            Job job = jobDAO.findOwnedBy(jobId, user.getId());
            if (job == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Job not found");
                return;
            }
            req.setAttribute("job", job);
            req.setAttribute("applicants", applicationDAO.findByJob(jobId));
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid job");
            return;
        } catch (SQLException e) {
            throw new ServletException("Could not load applicants", e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/applicants.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String status = req.getParameter("status");
        try {
            int jobId = Integer.parseInt(req.getParameter("jobId"));
            int applicationId = Integer.parseInt(req.getParameter("applicationId"));
            if (!Application.isValidStatus(status)) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid status");
                return;
            }
            boolean updated = applicationDAO.updateStatus(applicationId, user.getId(), status);
            req.getSession().setAttribute("flash", updated ? "Status updated." : "Application not found.");
            resp.sendRedirect(req.getContextPath() + "/recruiter/applicants?jobId=" + jobId);
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid request");
        } catch (SQLException e) {
            throw new ServletException("Could not update status", e);
        }
    }
}

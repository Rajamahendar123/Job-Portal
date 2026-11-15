package com.rajamahendar.jobportal.servlet;

import static com.rajamahendar.jobportal.util.Validation.clean;
import static com.rajamahendar.jobportal.util.Validation.lengthBetween;

import com.rajamahendar.jobportal.dao.JobDAO;
import com.rajamahendar.jobportal.model.Job;
import com.rajamahendar.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/recruiter/post-job")
public class PostJobServlet extends HttpServlet {

    private final JobDAO jobDAO = new JobDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/post-job.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");

        Job job = new Job();
        job.setRecruiterId(user.getId());
        job.setTitle(clean(req.getParameter("title")));
        job.setCompany(clean(req.getParameter("company")));
        job.setLocation(clean(req.getParameter("location")));
        job.setSalary(clean(req.getParameter("salary")));
        job.setDescription(clean(req.getParameter("description")));

        List<String> errors = new ArrayList<>();
        if (!lengthBetween(job.getTitle(), 2, 150)) errors.add("Job title is required (up to 150 characters).");
        if (!lengthBetween(job.getCompany(), 2, 100)) errors.add("Company name is required (up to 100 characters).");
        if (!lengthBetween(job.getLocation(), 2, 100)) errors.add("Location is required (up to 100 characters).");
        if (job.getSalary().length() > 50) errors.add("Salary text can be at most 50 characters.");
        if (!lengthBetween(job.getDescription(), 10, 5000)) errors.add("Description must be 10 to 5000 characters.");

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("job", job);
            req.getRequestDispatcher("/WEB-INF/jsp/post-job.jsp").forward(req, resp);
            return;
        }

        try {
            jobDAO.create(job);
        } catch (SQLException e) {
            throw new ServletException("Could not save job", e);
        }
        req.getSession().setAttribute("flash", "Job posted.");
        resp.sendRedirect(req.getContextPath() + "/recruiter/jobs");
    }
}

package com.rajamahendar.jobportal.servlet;

import static com.rajamahendar.jobportal.util.Validation.clean;

import com.rajamahendar.jobportal.dao.ApplicationDAO;
import com.rajamahendar.jobportal.dao.JobDAO;
import com.rajamahendar.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Collections;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** Lists and searches jobs. Seekers also see which jobs they have already applied to. */
@WebServlet("/jobs")
public class JobListServlet extends HttpServlet {

    private final JobDAO jobDAO = new JobDAO();
    private final ApplicationDAO applicationDAO = new ApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String q = clean(req.getParameter("q"));
        String loc = clean(req.getParameter("loc"));
        try {
            req.setAttribute("jobs", jobDAO.search(q, loc));
            req.setAttribute("appliedIds", user.isSeeker()
                    ? applicationDAO.findAppliedJobIds(user.getId())
                    : Collections.emptySet());
        } catch (SQLException e) {
            throw new ServletException("Could not load jobs", e);
        }
        req.setAttribute("q", q);
        req.setAttribute("loc", loc);
        req.getRequestDispatcher("/WEB-INF/jsp/jobs.jsp").forward(req, resp);
    }
}

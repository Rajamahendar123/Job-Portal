package com.rajamahendar.jobportal.filter;

import com.rajamahendar.jobportal.model.User;
import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Protects the logged-in pages: you must be signed in, and /seeker/* is for job seekers only
 * while /recruiter/* is for recruiters only (role-based access).
 */
@WebFilter(urlPatterns = {"/jobs", "/seeker/*", "/recruiter/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession session = request.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String path = request.getServletPath();
        boolean seekerOnly = path.startsWith("/seeker/");
        boolean recruiterOnly = path.startsWith("/recruiter/");
        if ((seekerOnly && !user.isSeeker()) || (recruiterOnly && !user.isRecruiter())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "You do not have access to this page");
            return;
        }
        chain.doFilter(req, res);
    }
}

package com.rajamahendar.jobportal.dao;

import com.rajamahendar.jobportal.model.Job;
import com.rajamahendar.jobportal.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** All database access for the jobs table. */
public class JobDAO {

    private static final String COLUMNS =
            "j.id, j.recruiter_id, j.title, j.company, j.location, j.salary, j.description, j.posted_at";

    public void create(Job job) throws SQLException {
        String sql = "INSERT INTO jobs (recruiter_id, title, company, location, salary, description) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, job.getRecruiterId());
            ps.setString(2, job.getTitle());
            ps.setString(3, job.getCompany());
            ps.setString(4, job.getLocation());
            ps.setString(5, job.getSalary());
            ps.setString(6, job.getDescription());
            ps.executeUpdate();
        }
    }

    /** Keyword matches title, company or description; location is matched separately. */
    public List<Job> search(String keyword, String location) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM jobs j "
                + "WHERE (j.title LIKE ? OR j.company LIKE ? OR j.description LIKE ?) "
                + "AND j.location LIKE ? ORDER BY j.posted_at DESC, j.id DESC";
        List<Job> jobs = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String k = "%" + keyword + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            ps.setString(3, k);
            ps.setString(4, "%" + location + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    jobs.add(map(rs));
                }
            }
        }
        return jobs;
    }

    /** A recruiter's own jobs, each with its number of applicants. */
    public List<Job> findByRecruiter(int recruiterId) throws SQLException {
        String sql = "SELECT " + COLUMNS + ", "
                + "(SELECT COUNT(*) FROM applications a WHERE a.job_id = j.id) AS applicant_count "
                + "FROM jobs j WHERE j.recruiter_id = ? ORDER BY j.posted_at DESC, j.id DESC";
        List<Job> jobs = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, recruiterId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Job job = map(rs);
                    job.setApplicantCount(rs.getInt("applicant_count"));
                    jobs.add(job);
                }
            }
        }
        return jobs;
    }

    /** Returns the job only if it belongs to this recruiter, otherwise null. */
    public Job findOwnedBy(int jobId, int recruiterId) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM jobs j WHERE j.id = ? AND j.recruiter_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, recruiterId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public boolean delete(int jobId, int recruiterId) throws SQLException {
        String sql = "DELETE FROM jobs WHERE id = ? AND recruiter_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, recruiterId);
            return ps.executeUpdate() > 0;
        }
    }

    private Job map(ResultSet rs) throws SQLException {
        Job job = new Job();
        job.setId(rs.getInt("id"));
        job.setRecruiterId(rs.getInt("recruiter_id"));
        job.setTitle(rs.getString("title"));
        job.setCompany(rs.getString("company"));
        job.setLocation(rs.getString("location"));
        job.setSalary(rs.getString("salary"));
        job.setDescription(rs.getString("description"));
        job.setPostedAt(rs.getTimestamp("posted_at"));
        return job;
    }
}

package com.rajamahendar.jobportal.dao;

import com.rajamahendar.jobportal.model.Application;
import com.rajamahendar.jobportal.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** All database access for the applications table. */
public class ApplicationDAO {

    /** Returns false if the seeker already applied (unique key) or the job no longer exists (foreign key). */
    public boolean apply(int jobId, int seekerId) throws SQLException {
        String sql = "INSERT INTO applications (job_id, seeker_id) VALUES (?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, seekerId);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException duplicateOrMissingJob) {
            return false;
        }
    }

    public Set<Integer> findAppliedJobIds(int seekerId) throws SQLException {
        String sql = "SELECT job_id FROM applications WHERE seeker_id = ?";
        Set<Integer> ids = new HashSet<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, seekerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getInt("job_id"));
                }
            }
        }
        return ids;
    }

    /** A seeker's applications with the job details (JOIN jobs). */
    public List<Application> findBySeeker(int seekerId) throws SQLException {
        String sql = "SELECT a.id, a.job_id, a.seeker_id, a.status, a.applied_at, j.title, j.company "
                + "FROM applications a JOIN jobs j ON j.id = a.job_id "
                + "WHERE a.seeker_id = ? ORDER BY a.applied_at DESC, a.id DESC";
        List<Application> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, seekerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Application a = base(rs);
                    a.setJobTitle(rs.getString("title"));
                    a.setCompany(rs.getString("company"));
                    list.add(a);
                }
            }
        }
        return list;
    }

    /** Applicants for one job with their names and emails (JOIN users). Check job ownership first. */
    public List<Application> findByJob(int jobId) throws SQLException {
        String sql = "SELECT a.id, a.job_id, a.seeker_id, a.status, a.applied_at, u.name, u.email "
                + "FROM applications a JOIN users u ON u.id = a.seeker_id "
                + "WHERE a.job_id = ? ORDER BY a.applied_at DESC, a.id DESC";
        List<Application> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Application a = base(rs);
                    a.setSeekerName(rs.getString("name"));
                    a.setSeekerEmail(rs.getString("email"));
                    list.add(a);
                }
            }
        }
        return list;
    }

    /** Only updates if the application is for one of this recruiter's jobs. */
    public boolean updateStatus(int applicationId, int recruiterId, String status) throws SQLException {
        String sql = "UPDATE applications SET status = ? WHERE id = ? "
                + "AND job_id IN (SELECT id FROM jobs WHERE recruiter_id = ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, applicationId);
            ps.setInt(3, recruiterId);
            return ps.executeUpdate() > 0;
        }
    }

    private Application base(ResultSet rs) throws SQLException {
        Application a = new Application();
        a.setId(rs.getInt("id"));
        a.setJobId(rs.getInt("job_id"));
        a.setSeekerId(rs.getInt("seeker_id"));
        a.setStatus(rs.getString("status"));
        a.setAppliedAt(rs.getTimestamp("applied_at"));
        return a;
    }
}

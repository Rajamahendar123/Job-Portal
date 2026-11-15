package com.rajamahendar.jobportal.dao;

import com.rajamahendar.jobportal.model.User;
import com.rajamahendar.jobportal.util.DBUtil;
import com.rajamahendar.jobportal.util.PasswordUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

/** All database access for the users table (JDBC + PreparedStatement). */
public class UserDAO {

    /** Returns false if the email is already registered. */
    public boolean register(String name, String email, String password, String role) throws SQLException {
        String sql = "INSERT INTO users (name, email, password_hash, role) VALUES (?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email.toLowerCase());
            ps.setString(3, PasswordUtil.hash(password));
            ps.setString(4, role);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException duplicateEmail) {
            return false;
        }
    }

    /** Returns the user if the email and password match, otherwise null. */
    public User authenticate(String email, String password) throws SQLException {
        String sql = "SELECT id, name, email, role, password_hash FROM users WHERE email = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() && PasswordUtil.verify(password, rs.getString("password_hash"))) {
                    return new User(rs.getInt("id"), rs.getString("name"),
                            rs.getString("email"), rs.getString("role"));
                }
            }
        }
        return null;
    }
}

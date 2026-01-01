package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.User;
import com.example.awdassignment5.util.PasswordUtil;

import java.sql.*;
import java.time.LocalDateTime;

public class UserDAO extends BaseDAO {

    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public boolean createParentUser(String fullName, String email, String plainPassword) throws SQLException {
        String sql = "INSERT INTO users (full_name, email, password_hash, role) VALUES (?,?,?, 'PARENT')";
        String hash = PasswordUtil.hashPassword(plainPassword);
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, hash);
            return ps.executeUpdate() == 1;
        }
    }

    public void updateLastLogin(int userId) throws SQLException {
        String sql = "UPDATE users SET last_login = NOW() WHERE id = ?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();
        }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setFullName(rs.getString("full_name"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setRole(rs.getString("role"));
        u.setActive(rs.getBoolean("is_active"));
        Timestamp ts = rs.getTimestamp("last_login");
        if (ts != null) u.setLastLogin(ts.toLocalDateTime());
        return u;
    }

    public boolean checkCredentials(String email, String plainPassword) throws SQLException {
        User user = findByEmail(email);
        return user != null && PasswordUtil.checkPassword(plainPassword, user.getPasswordHash());
    }
}

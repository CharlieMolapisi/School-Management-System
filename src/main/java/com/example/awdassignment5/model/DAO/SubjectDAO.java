package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO extends BaseDAO {

    public List<Subject> findAll() throws SQLException {
        String sql = "SELECT * FROM subjects";
        List<Subject> list = new ArrayList<>();
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public Subject findById(int id) throws SQLException {
        String sql = "SELECT * FROM subjects WHERE id=?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public void insert(Subject s) throws SQLException {
        String sql = "INSERT INTO subjects (name, code, description, is_active) VALUES (?,?,?,?)";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getCode());
            ps.setString(3, s.getDescription());
            ps.setBoolean(4, s.isActive());
            ps.executeUpdate();
        }
    }

    public void update(Subject s) throws SQLException {
        String sql = "UPDATE subjects SET name=?, code=?, description=?, is_active=? WHERE id=?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getCode());
            ps.setString(3, s.getDescription());
            ps.setBoolean(4, s.isActive());
            ps.setInt(5, s.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM subjects WHERE id=?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Subject> search(String keyword) throws SQLException {
        String sql = "SELECT * FROM subjects WHERE name LIKE ? OR code LIKE ?";
        List<Subject> list = new ArrayList<>();
        String pattern = "%" + keyword + "%";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pattern);
            ps.setString(2, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    private Subject mapRow(ResultSet rs) throws SQLException {
        Subject s = new Subject();
        s.setId(rs.getInt("id"));
        s.setName(rs.getString("name"));
        s.setCode(rs.getString("code"));
        s.setDescription(rs.getString("description"));
        s.setActive(rs.getBoolean("is_active"));
        return s;
    }
}


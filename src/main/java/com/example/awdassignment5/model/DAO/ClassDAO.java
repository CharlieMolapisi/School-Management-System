package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.SchoolClass;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassDAO extends BaseDAO {

    public List<SchoolClass> findAll() throws SQLException {
        String sql = "SELECT c.*, CONCAT(t.first_name, ' ', t.last_name) AS teacher_name " +
                "FROM classes c LEFT JOIN teachers t ON c.teacher_id = t.id";
        List<SchoolClass> list = new ArrayList<>();

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public SchoolClass findById(int id) throws SQLException {
        String sql = "SELECT c.*, CONCAT(t.first_name, ' ', t.last_name) AS teacher_name " +
                "FROM classes c LEFT JOIN teachers t ON c.teacher_id = t.id WHERE c.id=?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public void insert(SchoolClass c) throws SQLException {
        String sql = "INSERT INTO classes (name, grade_level, section, teacher_id, room_number, capacity, academic_year, is_active) " +
                "VALUES (?,?,?,?,?,?,?,?)";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setInt(2, c.getGradeLevel());
            ps.setString(3, c.getSection());
            if (c.getTeacherId() != null) ps.setInt(4, c.getTeacherId());
            else ps.setNull(4, Types.INTEGER);
            ps.setString(5, c.getRoomNumber());
            ps.setInt(6, c.getCapacity());
            ps.setString(7, c.getAcademicYear());
            ps.setBoolean(8, c.isActive());
            ps.executeUpdate();
        }
    }

    public void update(SchoolClass c) throws SQLException {
        String sql = "UPDATE classes SET name=?, grade_level=?, section=?, teacher_id=?, " +
                "room_number=?, capacity=?, academic_year=?, is_active=? WHERE id=?";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setInt(2, c.getGradeLevel());
            ps.setString(3, c.getSection());
            if (c.getTeacherId() != null) ps.setInt(4, c.getTeacherId());
            else ps.setNull(4, Types.INTEGER);
            ps.setString(5, c.getRoomNumber());
            ps.setInt(6, c.getCapacity());
            ps.setString(7, c.getAcademicYear());
            ps.setBoolean(8, c.isActive());
            ps.setInt(9, c.getId());

            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM classes WHERE id=?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<SchoolClass> search(String keyword) throws SQLException {
        String sql = "SELECT c.*, CONCAT(t.first_name, ' ', t.last_name) AS teacher_name " +
                "FROM classes c LEFT JOIN teachers t ON c.teacher_id = t.id " +
                "WHERE c.name LIKE ? OR c.academic_year LIKE ?";
        List<SchoolClass> list = new ArrayList<>();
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

    private SchoolClass mapRow(ResultSet rs) throws SQLException {
        SchoolClass c = new SchoolClass();
        c.setId(rs.getInt("id"));
        c.setName(rs.getString("name"));
        c.setGradeLevel(rs.getInt("grade_level"));
        c.setSection(rs.getString("section"));
        int tid = rs.getInt("teacher_id");
        if (!rs.wasNull()) c.setTeacherId(tid);
        c.setRoomNumber(rs.getString("room_number"));
        c.setCapacity(rs.getInt("capacity"));
        c.setAcademicYear(rs.getString("academic_year"));
        c.setActive(rs.getBoolean("is_active"));
        try {
            c.setTeacherName(rs.getString("teacher_name"));
        } catch (SQLException ignored) {}
        return c;
    }
}


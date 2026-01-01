package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.Enrollment;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO extends BaseDAO {

    public void enrolStudent(int studentId, int classId, String academicYear) throws SQLException {
        String sql = "INSERT INTO enrollments (student_id, class_id, academic_year, status, enrollment_date) " +
                "VALUES (?,?,?,?,?)";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, classId);
            ps.setString(3, academicYear);
            ps.setString(4, "Active");
            ps.setDate(5, Date.valueOf(LocalDate.now()));
            ps.executeUpdate();
        }
    }

    public List<Enrollment> findByStudent(int studentId) throws SQLException {
        String sql = "SELECT e.*, s.first_name, s.last_name, c.name AS class_name " +
                "FROM enrollments e " +
                "JOIN students s ON e.student_id = s.id " +
                "JOIN classes c ON e.class_id = c.id " +
                "WHERE e.student_id = ?";
        List<Enrollment> list = new ArrayList<>();

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    private Enrollment mapRow(ResultSet rs) throws SQLException {
        Enrollment e = new Enrollment();
        e.setId(rs.getInt("id"));
        e.setStudentId(rs.getInt("student_id"));
        e.setClassId(rs.getInt("class_id"));
        Date d = rs.getDate("enrollment_date");
        if (d != null) e.setEnrollmentDate(d.toLocalDate());
        e.setStatus(rs.getString("status"));
        e.setAcademicYear(rs.getString("academic_year"));
        try {
            String studentName = rs.getString("first_name") + " " + rs.getString("last_name");
            e.setStudentName(studentName);
            e.setClassName(rs.getString("class_name"));
        } catch (SQLException ignored) {}
        return e;
    }
}

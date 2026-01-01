package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.Grade;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GradeDAO extends BaseDAO {

    public void insertGrade(Grade g) throws SQLException {
        String sql = "INSERT INTO student_subject_grades " +
                "(student_id, subject_id, class_id, assessment_type, assessment_name, " +
                "marks_obtained, total_marks, grade, assessment_date, remarks) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, g.getStudentId());
            ps.setInt(2, g.getSubjectId());
            ps.setInt(3, g.getClassId());
            ps.setString(4, g.getAssessmentType());
            ps.setString(5, g.getAssessmentName());
            ps.setDouble(6, g.getMarksObtained());
            ps.setDouble(7, g.getTotalMarks());
            ps.setString(8, g.getGrade());
            ps.setDate(9, Date.valueOf(g.getAssessmentDate()));
            ps.setString(10, g.getRemarks());

            ps.executeUpdate();
        }
    }

    public List<Grade> findByStudent(int studentId) throws SQLException {
        String sql = "SELECT g.*, s.first_name, s.last_name, sub.name AS subject_name, c.name AS class_name " +
                "FROM student_subject_grades g " +
                "JOIN students s ON g.student_id = s.id " +
                "JOIN subjects sub ON g.subject_id = sub.id " +
                "JOIN classes c ON g.class_id = c.id " +
                "WHERE g.student_id = ?";
        List<Grade> list = new ArrayList<>();

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    private Grade mapRow(ResultSet rs) throws SQLException {
        Grade g = new Grade();
        g.setId(rs.getInt("id"));
        g.setStudentId(rs.getInt("student_id"));
        g.setSubjectId(rs.getInt("subject_id"));
        g.setClassId(rs.getInt("class_id"));
        g.setAssessmentType(rs.getString("assessment_type"));
        g.setAssessmentName(rs.getString("assessment_name"));
        g.setMarksObtained(rs.getDouble("marks_obtained"));
        g.setTotalMarks(rs.getDouble("total_marks"));
        double perc = rs.getDouble("percentage");
        if (!rs.wasNull()) g.setPercentage(perc);
        g.setGrade(rs.getString("grade"));
        Date d = rs.getDate("assessment_date");
        if (d != null) g.setAssessmentDate(d.toLocalDate());
        g.setRemarks(rs.getString("remarks"));
        try {
            g.setStudentName(rs.getString("first_name") + " " + rs.getString("last_name"));
            g.setSubjectName(rs.getString("subject_name"));
            g.setClassName(rs.getString("class_name"));
        } catch (SQLException ignored) {}
        return g;
    }
}


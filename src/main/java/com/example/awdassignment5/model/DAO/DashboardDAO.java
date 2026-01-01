package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.Student;
import com.example.awdassignment5.util.DBConnectionPool;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class DashboardDAO {

    private final DataSource dataSource;

    public DashboardDAO() {
        this.dataSource = DBConnectionPool.getDataSource();
    }

    // -------------------------------------------------
    // Simple counters
    // -------------------------------------------------

    public int getTotalStudents() throws SQLException {
        String sql = "SELECT COUNT(*) FROM students";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int getTotalTeachers() throws SQLException {
        String sql = "SELECT COUNT(*) FROM teachers";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int getTotalClasses() throws SQLException {
        String sql = "SELECT COUNT(*) FROM classes";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int getTotalSubjects() throws SQLException {
        String sql = "SELECT COUNT(*) FROM subjects";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int getActiveEnrollments() throws SQLException {
        String sql = "SELECT COUNT(*) FROM enrollments WHERE status = 'Active'";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    // -------------------------------------------------
    // Recent students
    // -------------------------------------------------

    public List<Student> getRecentStudents(int limit) throws SQLException {
        List<Student> list = new ArrayList<>();

        String sql = """
                SELECT s.*, c.name AS class_name
                FROM students s
                LEFT JOIN classes c ON s.class_id = c.id
                ORDER BY s.created_at DESC
                LIMIT ?
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = mapStudent(rs);
                    s.setClassName(rs.getString("class_name"));
                    list.add(s);
                }
            }
        }

        return list;
    }

    // -------------------------------------------------
    // Top students overall (by average percentage)
    // -------------------------------------------------

    public List<Student> getTopStudentsOverall(int limit) throws SQLException {
        List<Student> list = new ArrayList<>();

        String sql = """
                SELECT 
                    s.id,
                    s.first_name,
                    s.last_name,
                    s.birth_certificate_no,
                    c.name AS class_name,
                    ROUND(AVG(g.percentage), 2) AS overall_average
                FROM students s
                JOIN student_subject_grades g ON g.student_id = s.id
                LEFT JOIN classes c ON s.class_id = c.id
                GROUP BY s.id, s.first_name, s.last_name, s.birth_certificate_no, c.name
                HAVING overall_average IS NOT NULL
                ORDER BY overall_average DESC
                LIMIT ?
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setFirstName(rs.getString("first_name"));
                    s.setLastName(rs.getString("last_name"));
                    s.setBirthCertificateNo(rs.getString("birth_certificate_no"));
                    s.setClassName(rs.getString("class_name"));
                    s.setOverallAverage(rs.getDouble("overall_average"));
                    list.add(s);
                }
            }
        }

        return list;
    }

    // -------------------------------------------------
    // Helper to map Student from ResultSet
    // -------------------------------------------------

    private Student mapStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getInt("id"));
        s.setFirstName(rs.getString("first_name"));
        s.setLastName(rs.getString("last_name"));
        s.setBirthCertificateNo(rs.getString("birth_certificate_no"));
        s.setGender(rs.getString("gender"));

        // Convert java.sql.Date -> LocalDate safely
        Date dobSql = rs.getDate("dob");
        if (dobSql != null) {
            s.setDob(dobSql.toLocalDate());
        }

        s.setAddress(rs.getString("address"));
        s.setGuardianName(rs.getString("guardian_name"));
        s.setGuardianContactNo(rs.getString("guardian_contact_no"));
        s.setGuardianEmail(rs.getString("guardian_email"));

        Date regSql = rs.getDate("registration_date");
        if (regSql != null) {
            s.setRegistrationDate(regSql.toLocalDate());
        }

        s.setStatus(rs.getString("status"));
        s.setClassId(rs.getInt("class_id"));
        s.setNotes(rs.getString("notes"));
        return s;
    }
}

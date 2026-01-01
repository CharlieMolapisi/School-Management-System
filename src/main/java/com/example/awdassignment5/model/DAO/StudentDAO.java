package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.Student;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO extends BaseDAO {

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT s.*, c.name AS class_name " +
                "FROM students s LEFT JOIN classes c ON s.class_id = c.id";
        List<Student> list = new ArrayList<>();

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public Student findById(int id) throws SQLException {
        String sql = "SELECT s.*, c.name AS class_name " +
                "FROM students s LEFT JOIN classes c ON s.class_id = c.id WHERE s.id = ?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public void insert(Student s) throws SQLException {
        String sql = "INSERT INTO students " +
                "(first_name, last_name, birth_certificate_no, gender, dob, address, " +
                " guardian_name, guardian_contact_no, guardian_email, registration_date, status, class_id, notes, user_id) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?, ?, ?, ?)";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setString(3, s.getBirthCertificateNo());
            ps.setString(4, s.getGender());
            ps.setDate(5, Date.valueOf(s.getDob()));
            ps.setString(6, s.getAddress());
            ps.setString(7, s.getGuardianName());
            ps.setString(8, s.getGuardianContactNo());
            ps.setString(9, s.getGuardianEmail());
            ps.setDate(10, s.getRegistrationDate() != null ?
                    Date.valueOf(s.getRegistrationDate()) : new Date(System.currentTimeMillis()));
            ps.setString(11, s.getStatus());
            if (s.getClassId() != null) ps.setInt(12, s.getClassId());
            else ps.setNull(12, Types.INTEGER);
            ps.setString(13, s.getNotes());
            if (s.getUserId() != null) ps.setInt(14, s.getUserId());
            else ps.setNull(14, Types.INTEGER);

            ps.executeUpdate();
        }
    }

    public void update(Student s) throws SQLException {
        String sql = "UPDATE students SET first_name=?, last_name=?, gender=?, dob=?, address=?, " +
                "guardian_name=?, guardian_contact_no=?, guardian_email=?, status=?, class_id=?, notes=? " +
                "WHERE id=?";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setString(3, s.getGender());
            ps.setDate(4, Date.valueOf(s.getDob()));
            ps.setString(5, s.getAddress());
            ps.setString(6, s.getGuardianName());
            ps.setString(7, s.getGuardianContactNo());
            ps.setString(8, s.getGuardianEmail());
            ps.setString(9, s.getStatus());
            if (s.getClassId() != null) ps.setInt(10, s.getClassId());
            else ps.setNull(10, Types.INTEGER);
            ps.setString(11, s.getNotes());
            ps.setInt(12, s.getId());

            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Student> search(String keyword) throws SQLException {
        String sql = "SELECT s.*, c.name AS class_name " +
                "FROM students s LEFT JOIN classes c ON s.class_id = c.id " +
                "WHERE s.first_name LIKE ? OR s.last_name LIKE ? " +
                " OR s.birth_certificate_no LIKE ? OR s.guardian_name LIKE ?";

        List<Student> list = new ArrayList<>();
        String pattern = "%" + keyword + "%";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ps.setString(4, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Student> findTop5ByClass(int classId) throws SQLException {
        String sql =
                "SELECT s.*, c.name AS class_name, AVG(g.percentage) AS avg_percentage " +
                        "FROM student_subject_grades g " +
                        "JOIN students s ON g.student_id = s.id " +
                        "JOIN classes c ON g.class_id = c.id " +
                        "WHERE c.id = ? " +
                        "GROUP BY s.id " +
                        "ORDER BY avg_percentage DESC " +
                        "LIMIT 5";

        List<Student> list = new ArrayList<>();
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, classId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = mapRow(rs);
                    s.setOverallAverage(rs.getDouble("avg_percentage"));
                    list.add(s);
                }
            }
        }
        return list;
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getInt("id"));
        s.setFirstName(rs.getString("first_name"));
        s.setLastName(rs.getString("last_name"));
        s.setBirthCertificateNo(rs.getString("birth_certificate_no"));
        s.setGender(rs.getString("gender"));
        Date dob = rs.getDate("dob");
        if (dob != null) s.setDob(dob.toLocalDate());
        s.setAddress(rs.getString("address"));
        s.setGuardianName(rs.getString("guardian_name"));
        s.setGuardianContactNo(rs.getString("guardian_contact_no"));
        s.setGuardianEmail(rs.getString("guardian_email"));
        Date reg = rs.getDate("registration_date");
        if (reg != null) s.setRegistrationDate(reg.toLocalDate());
        s.setStatus(rs.getString("status"));
        int classId = rs.getInt("class_id");
        if (!rs.wasNull()) s.setClassId(classId);
        s.setNotes(rs.getString("notes"));
        int userId = rs.getInt("user_id");
        if (!rs.wasNull()) s.setUserId(userId);
        try {
            s.setClassName(rs.getString("class_name"));
        } catch (SQLException ignored) {}
        return s;
    }
}

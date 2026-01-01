package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.model.BEANS.Teacher;

import java.sql.*;
import java.time.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO extends BaseDAO {

    public List<Teacher> findAll() throws SQLException {
        String sql = "SELECT * FROM teachers";
        List<Teacher> list = new ArrayList<>();
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public Teacher findById(int id) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE id = ?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public void insert(Teacher t) throws SQLException {
        String sql = "INSERT INTO teachers (user_id, employee_id, first_name, last_name, gender, dob, " +
                "contact_no, address, qualification, specialization, hire_date, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getUserId());
            ps.setString(2, t.getEmployeeId());
            ps.setString(3, t.getFirstName());
            ps.setString(4, t.getLastName());
            ps.setString(5, t.getGender());
            ps.setDate(6, Date.valueOf(t.getDob()));
            ps.setString(7, t.getContactNo());
            ps.setString(8, t.getAddress());
            ps.setString(9, t.getQualification());
            ps.setString(10, t.getSpecialization());
            ps.setDate(11, Date.valueOf(t.getHireDate()));
            ps.setString(12, t.getStatus());

            ps.executeUpdate();
        }
    }

    public void update(Teacher t) throws SQLException {
        String sql = "UPDATE teachers SET employee_id=?, first_name=?, last_name=?, gender=?, dob=?," +
                "contact_no=?, address=?, qualification=?, specialization=?, hire_date=?, status=? WHERE id=?";

        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getEmployeeId());
            ps.setString(2, t.getFirstName());
            ps.setString(3, t.getLastName());
            ps.setString(4, t.getGender());
            ps.setDate(5, Date.valueOf(t.getDob()));
            ps.setString(6, t.getContactNo());
            ps.setString(7, t.getAddress());
            ps.setString(8, t.getQualification());
            ps.setString(9, t.getSpecialization());
            ps.setDate(10, Date.valueOf(t.getHireDate()));
            ps.setString(11, t.getStatus());
            ps.setInt(12, t.getId());

            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM teachers WHERE id=?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Teacher> search(String keyword) throws SQLException {
        String sql = "SELECT * FROM teachers " +
                "WHERE first_name LIKE ? OR last_name LIKE ? OR employee_id LIKE ? OR specialization LIKE ?";
        List<Teacher> list = new ArrayList<>();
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

    private Teacher mapRow(ResultSet rs) throws SQLException {
        Teacher t = new Teacher();
        t.setId(rs.getInt("id"));
        t.setUserId(rs.getInt("user_id"));
        t.setEmployeeId(rs.getString("employee_id"));
        t.setFirstName(rs.getString("first_name"));
        t.setLastName(rs.getString("last_name"));
        t.setGender(rs.getString("gender"));
        Date dob = rs.getDate("dob");
        if (dob != null) t.setDob(dob.toLocalDate());
        t.setContactNo(rs.getString("contact_no"));
        t.setAddress(rs.getString("address"));
        t.setQualification(rs.getString("qualification"));
        t.setSpecialization(rs.getString("specialization"));
        Date hire = rs.getDate("hire_date");
        if (hire != null) t.setHireDate(hire.toLocalDate());
        t.setStatus(rs.getString("status"));
        return t;
    }
}


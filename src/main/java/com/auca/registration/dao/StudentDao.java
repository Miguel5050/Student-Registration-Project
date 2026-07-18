package com.auca.registration.dao;

import com.auca.registration.model.Student;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    public void save(Student student) throws SQLException {
        String sql = "INSERT INTO students (reg_no, first_name, last_name, date_of_birth, department_code) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getRegNo());
            statement.setString(2, student.getFirstName());
            statement.setString(3, student.getLastName());
            statement.setDate(4, Date.valueOf(student.getDateOfBirth()));
            statement.setString(5, student.getDepartmentCode());
            statement.executeUpdate();
        }
    }

    public Student findByRegNo(String regNo) throws SQLException {
        String sql = "SELECT reg_no, first_name, last_name, date_of_birth, department_code FROM students WHERE reg_no = ?";
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, regNo);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT reg_no, first_name, last_name, date_of_birth, department_code FROM students";
        List<Student> students = new ArrayList<>();
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                students.add(mapRow(rs));
            }
        }
        return students;
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setRegNo(rs.getString("reg_no"));
        student.setFirstName(rs.getString("first_name"));
        student.setLastName(rs.getString("last_name"));
        student.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        student.setDepartmentCode(rs.getString("department_code"));
        return student;
    }
}

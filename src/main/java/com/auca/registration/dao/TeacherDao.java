package com.auca.registration.dao;

import com.auca.registration.model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TeacherDao {

    public void save(Teacher teacher) throws SQLException {
        String sql = "INSERT INTO teachers (code, names, qualification) VALUES (?, ?, ?)";
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, teacher.getCode());
            statement.setString(2, teacher.getNames());
            statement.setString(3, teacher.getQualification());
            statement.executeUpdate();
        }
    }

    public List<Teacher> findAll() throws SQLException {
        String sql = "SELECT code, names, qualification FROM teachers ORDER BY code";
        List<Teacher> teachers = new ArrayList<>();
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Teacher teacher = new Teacher();
                teacher.setCode(rs.getString("code"));
                teacher.setNames(rs.getString("names"));
                teacher.setQualification(rs.getString("qualification"));
                teachers.add(teacher);
            }
        }
        return teachers;
    }
}

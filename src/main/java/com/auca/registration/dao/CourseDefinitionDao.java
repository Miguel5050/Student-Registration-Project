package com.auca.registration.dao;

import com.auca.registration.model.CourseDefinition;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseDefinitionDao {

    public void save(CourseDefinition courseDefinition) throws SQLException {
        String sql = "INSERT INTO course_definitions (code, name, description, department_code) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, courseDefinition.getCode());
            statement.setString(2, courseDefinition.getName());
            statement.setString(3, courseDefinition.getDescription());
            statement.setString(4, courseDefinition.getDepartmentCode());
            statement.executeUpdate();
        }
    }

    public List<CourseDefinition> findAll() throws SQLException {
        String sql = "SELECT code, name, description, department_code FROM course_definitions ORDER BY code";
        List<CourseDefinition> courses = new ArrayList<>();
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                CourseDefinition course = new CourseDefinition();
                course.setCode(rs.getString("code"));
                course.setName(rs.getString("name"));
                course.setDescription(rs.getString("description"));
                course.setDepartmentCode(rs.getString("department_code"));
                courses.add(course);
            }
        }
        return courses;
    }
}

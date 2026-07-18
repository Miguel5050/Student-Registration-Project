package com.auca.registration.dao;

import com.auca.registration.model.StudentRegistration;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentRegistrationDao {

    public void save(StudentRegistration registration) throws SQLException {
        String sql = "INSERT INTO student_registrations (student_reg_no, semester_id, registration_date, department_code) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, registration.getStudentId());
            statement.setString(2, registration.getSemesterId());
            statement.setDate(3, Date.valueOf(registration.getRegistrationDate()));
            statement.setString(4, registration.getDepartmentCode());
            statement.executeUpdate();
        }
    }
}

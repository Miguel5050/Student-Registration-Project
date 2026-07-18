package com.auca.registration.dao;

import com.auca.registration.model.ReportRow;
import com.auca.registration.model.StudentCourse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentCourseDao {

    public void save(StudentCourse studentCourse) throws SQLException {
        String sql = "INSERT INTO student_courses (student_reg_no, course_code, semester_id, tutor_code, assistant_code, credits, results) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, studentCourse.getStudentId());
            statement.setString(2, studentCourse.getCourseCode());
            statement.setString(3, studentCourse.getSemesterId());
            statement.setString(4, studentCourse.getTutorCode());
            statement.setString(5, studentCourse.getAssistantCode());
            if (studentCourse.getCredits() == null) {
                statement.setNull(6, java.sql.Types.INTEGER);
            } else {
                statement.setInt(6, studentCourse.getCredits());
            }
            if (studentCourse.getResults() == null) {
                statement.setNull(7, java.sql.Types.NUMERIC);
            } else {
                statement.setBigDecimal(7, studentCourse.getResults());
            }
            statement.executeUpdate();
        }
    }

    public List<ReportRow> findAll() throws SQLException {
        String sql = "SELECT sc.student_reg_no, s.first_name || ' ' || s.last_name AS student_name, sc.course_code, cd.name AS course_name, sc.semester_id, sc.tutor_code, sc.assistant_code, sc.credits, sc.results " +
                "FROM student_courses sc " +
                "LEFT JOIN students s ON sc.student_reg_no = s.reg_no " +
                "LEFT JOIN course_definitions cd ON sc.course_code = cd.code " +
                "ORDER BY sc.semester_id, sc.student_reg_no, sc.course_code";
        List<ReportRow> rows = new ArrayList<>();
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                rows.add(new ReportRow(
                        rs.getString("student_reg_no"),
                        rs.getString("student_name"),
                        rs.getString("course_code"),
                        rs.getString("course_name"),
                        rs.getString("semester_id"),
                        rs.getString("tutor_code"),
                        rs.getString("assistant_code"),
                        rs.getString("credits"),
                        rs.getString("results")
                ));
            }
        }
        return rows;
    }
}

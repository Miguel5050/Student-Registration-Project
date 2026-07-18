package com.auca.registration.dao;

import com.auca.registration.model.ReportRow;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReportDao {

    public List<ReportRow> findStudentsBySemester(String semesterId) throws SQLException {
        String sql = "SELECT s.reg_no, s.first_name, s.last_name, sr.department_code FROM students s " +
                "JOIN student_registrations sr ON s.reg_no = sr.student_reg_no " +
                "WHERE sr.semester_id = ? ORDER BY s.reg_no";
        return queryReport(sql, semesterId);
    }

    public List<ReportRow> findStudentsByDepartmentAndSemester(String departmentCode, String semesterId) throws SQLException {
        String sql = "SELECT s.reg_no, s.first_name, s.last_name, sr.department_code FROM students s " +
                "JOIN student_registrations sr ON s.reg_no = sr.student_reg_no " +
                "WHERE sr.department_code = ? AND sr.semester_id = ? ORDER BY s.reg_no";
        return queryReport(sql, departmentCode, semesterId);
    }

    public List<ReportRow> findStudentsByCourseAndSemester(String courseCode, String semesterId) throws SQLException {
        String sql = "SELECT s.reg_no, s.first_name, s.last_name, c.course_code FROM students s " +
                "JOIN student_courses c ON s.reg_no = c.student_reg_no " +
                "WHERE c.course_code = ? AND c.semester_id = ? ORDER BY s.reg_no";
        return queryReport(sql, courseCode, semesterId);
    }

    public List<ReportRow> findCoursesByDepartmentAndSemester(String departmentCode, String semesterId) throws SQLException {
        String sql = "SELECT DISTINCT c.course_code, cd.name, c.semester_id, c.tutor_code, c.assistant_code FROM student_courses c " +
                "JOIN course_definitions cd ON c.course_code = cd.code " +
                "WHERE cd.department_code = ? AND c.semester_id = ? ORDER BY c.course_code";
        return queryReport(sql, departmentCode, semesterId);
    }

    public List<ReportRow> findCoursesByStudent(String studentRegNo) throws SQLException {
        String sql = "SELECT c.course_code, c.semester_id, c.tutor_code, c.assistant_code FROM student_courses c " +
                "WHERE c.student_reg_no = ? ORDER BY c.semester_id, c.course_code";
        return queryReport(sql, studentRegNo);
    }

    private List<ReportRow> queryReport(String sql, String... params) throws SQLException {
        List<ReportRow> rows = new ArrayList<>();
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                statement.setString(i + 1, params[i]);
            }
            try (ResultSet rs = statement.executeQuery()) {
                int columnCount = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    String[] columns = new String[columnCount];
                    for (int i = 0; i < columnCount; i++) {
                        columns[i] = rs.getString(i + 1);
                    }
                    rows.add(new ReportRow(columns));
                }
            }
        }
        return rows;
    }
}

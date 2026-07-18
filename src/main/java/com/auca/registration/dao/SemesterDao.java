package com.auca.registration.dao;

import com.auca.registration.model.Semester;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SemesterDao {

    public void save(Semester semester) throws SQLException {
        String sql = "INSERT INTO semesters (id, name, start_date, end_date) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, semester.getId());
            statement.setString(2, semester.getName());
            statement.setDate(3, java.sql.Date.valueOf(semester.getStartDate()));
            statement.setDate(4, java.sql.Date.valueOf(semester.getEndDate()));
            statement.executeUpdate();
        }
    }

    public List<Semester> findAll() throws SQLException {
        String sql = "SELECT id, name, start_date, end_date FROM semesters ORDER BY start_date";
        List<Semester> semesters = new ArrayList<>();
        try (Connection connection = ConnectionManager.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Semester semester = new Semester();
                semester.setId(rs.getString("id"));
                semester.setName(rs.getString("name"));
                semester.setStartDate(rs.getDate("start_date").toLocalDate());
                semester.setEndDate(rs.getDate("end_date").toLocalDate());
                semesters.add(semester);
            }
        }
        return semesters;
    }
}

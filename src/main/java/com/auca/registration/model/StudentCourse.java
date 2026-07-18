package com.auca.registration.model;

import java.math.BigDecimal;

public class StudentCourse {
    private String studentId;
    private String courseCode;
    private String semesterId;
    private String tutorCode;
    private String assistantCode;
    private Integer credits;
    private BigDecimal results;

    public StudentCourse() {}

    public StudentCourse(String studentId, String courseCode, String semesterId, String tutorCode, String assistantCode, Integer credits, BigDecimal results) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.semesterId = semesterId;
        this.tutorCode = tutorCode;
        this.assistantCode = assistantCode;
        this.credits = credits;
        this.results = results;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
    }

    public String getTutorCode() {
        return tutorCode;
    }

    public void setTutorCode(String tutorCode) {
        this.tutorCode = tutorCode;
    }

    public String getAssistantCode() {
        return assistantCode;
    }

    public void setAssistantCode(String assistantCode) {
        this.assistantCode = assistantCode;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public BigDecimal getResults() {
        return results;
    }

    public void setResults(BigDecimal results) {
        this.results = results;
    }
}

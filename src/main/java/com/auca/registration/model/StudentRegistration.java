package com.auca.registration.model;

import java.time.LocalDate;

public class StudentRegistration {
    private String studentId;
    private LocalDate registrationDate;
    private String departmentCode;
    private String semesterId;

    public StudentRegistration() {}

    public StudentRegistration(String studentId, LocalDate registrationDate, String departmentCode, String semesterId) {
        this.studentId = studentId;
        this.registrationDate = registrationDate;
        this.departmentCode = departmentCode;
        this.semesterId = semesterId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public String getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(String semesterId) {
        this.semesterId = semesterId;
    }
}

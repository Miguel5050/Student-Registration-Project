package com.auca.registration.model;

public class Course {
    private String studentRegNo;
    private String courseCode;
    private String semesterId;
    private String tutorCode;
    private String assistantCode;

    public Course() {}

    public Course(String studentRegNo, String courseCode, String semesterId, String tutorCode, String assistantCode) {
        this.studentRegNo = studentRegNo;
        this.courseCode = courseCode;
        this.semesterId = semesterId;
        this.tutorCode = tutorCode;
        this.assistantCode = assistantCode;
    }

    public String getStudentRegNo() {
        return studentRegNo;
    }

    public void setStudentRegNo(String studentRegNo) {
        this.studentRegNo = studentRegNo;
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
}

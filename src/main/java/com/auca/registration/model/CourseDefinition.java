package com.auca.registration.model;

public class CourseDefinition {
    private String code;
    private String name;
    private String description;
    private String departmentCode;

    public CourseDefinition() {}

    public CourseDefinition(String code, String name, String description, String departmentCode) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.departmentCode = departmentCode;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}

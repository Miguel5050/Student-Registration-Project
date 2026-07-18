package com.auca.registration.model;

public class Teacher {
    private String code;
    private String names;
    private String qualification;

    public Teacher() {}

    public Teacher(String code, String names, String qualification) {
        this.code = code;
        this.names = names;
        this.qualification = qualification;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNames() {
        return names;
    }

    public void setNames(String names) {
        this.names = names;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
}

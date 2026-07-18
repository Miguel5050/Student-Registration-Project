package com.auca.registration.model;

public class ReportRow {
    private final String[] columns;

    public ReportRow(String... columns) {
        this.columns = columns;
    }

    public String[] getColumns() {
        return columns;
    }
}

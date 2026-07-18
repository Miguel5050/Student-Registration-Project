-- PostgreSQL schema for AUCA Student Registration Module

CREATE TABLE academic_units (
    code VARCHAR(50) PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    unit_type VARCHAR(50) NOT NULL
);

CREATE TABLE semesters (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL
);

CREATE TABLE students (
    reg_no VARCHAR(50) PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    department_code VARCHAR(50) NOT NULL
);

CREATE TABLE teachers (
    code VARCHAR(50) PRIMARY KEY,
    names VARCHAR(200) NOT NULL,
    qualification VARCHAR(50) NOT NULL
);

CREATE TABLE course_definitions (
    code VARCHAR(50) PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    department_code VARCHAR(50) NOT NULL
);

CREATE TABLE student_registrations (
    id SERIAL PRIMARY KEY,
    student_reg_no VARCHAR(50) NOT NULL REFERENCES students(reg_no),
    semester_id VARCHAR(50) NOT NULL REFERENCES semesters(id),
    registration_date DATE NOT NULL,
    department_code VARCHAR(50) NOT NULL
);

CREATE TABLE student_courses (
    id SERIAL PRIMARY KEY,
    student_reg_no VARCHAR(50) NOT NULL REFERENCES students(reg_no),
    course_code VARCHAR(50) NOT NULL REFERENCES course_definitions(code),
    semester_id VARCHAR(50) NOT NULL REFERENCES semesters(id),
    tutor_code VARCHAR(50) REFERENCES teachers(code),
    assistant_code VARCHAR(50) REFERENCES teachers(code),
    credits INTEGER,
    results NUMERIC(5,2)
);

-- Sample data
INSERT INTO academic_units (code, name, unit_type) VALUES
('PRG', 'Programme', 'PROGRAMME'),
('FAC', 'Faculty', 'FACULTY'),
('DEP', 'Department', 'DEPARTMENT');

INSERT INTO semesters (id, name, start_date, end_date) VALUES
('2026S1', 'Semester 1 2026', '2026-01-10', '2026-05-15'),
('2026S2', 'Semester 2 2026', '2026-08-01', '2026-12-10');

INSERT INTO teachers (code, names, qualification) VALUES
('TUT01', 'Dr. Alice Mwanje', 'PHD'),
('AST01', 'Mr. James Kato', 'MASTER');

INSERT INTO course_definitions (code, name, description, department_code) VALUES
('CS101', 'Introduction to Computing', 'Basic computing course', 'CS'),
('CS201', 'Data Structures', 'Intermediate algorithms and structures', 'CS'),
('ENG101', 'English Composition', 'Writing and communication skills', 'ENG');

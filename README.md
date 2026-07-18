 AUCA Student Registration Module

A Java JSP/Maven web application for managing student registration, course enrollment, and reporting for a university-style academic unit.

Features

- Student registration with department and semester association
- Course enrollment with tutor and assistant assignment
- Semester management
- Teacher management
- Course definition management
- Reporting endpoints for:
  - students per semester
  - students per department and semester
  - students per course and semester
  - courses per department and semester
  - courses per student

 Architecture

- Java 17
- Jakarta Servlet / JSP
- PostgreSQL database backend
- HikariCP connection pooling
- Maven build

Project Structure

- `src/main/java/com/auca/registration/model` - domain classes
- `src/main/java/com/auca/registration/dao` - database access objects
- `src/main/java/com/auca/registration/servlet` - servlets and controllers
- `src/main/webapp/WEB-INF` - JSP views and deployment descriptor
- `database.sql` - PostgreSQL schema and sample data

Prerequisites

- Java 17 JDK
- PostgreSQL
- Apache Tomcat 11 or another Jakarta Servlet 6 capable server
- GitHub repository: `https://github.com/Miguel5050/Student-Registration-Project.git`

Database Setup

1. Create the PostgreSQL database:

```bash
createdb auca_registration
```

2. Load the schema:

```bash
psql -d auca_registration -f database.sql
```

3. Update database credentials in `src/main/java/com/auca/registration/dao/ConnectionManager.java` if required.

```java
config.setJdbcUrl("jdbc:postgresql://localhost:5432/auca_registration");
config.setUsername("postgres");
config.setPassword("postgres");
```

Build and Run

Option 1: Use included Maven binary

The repository includes a local Maven bundle at `apache-maven-3.9.16`.

```bash
cd "c:\Users\migue\Desktop\New Folder (2)"
./apache-maven-3.9.16/bin/mvn.cmd clean package
```

 Option 2: Use globally installed Maven

```bash
cd "c:\Users\migue\Desktop\New Folder (2)"
mvn clean package
```

 Deploy to Tomcat

1. Configure Tomcat in IntelliJ or your IDE.
2. Deploy the generated WAR from `target/student-registration.war`.
3. Start Tomcat.

 Application URLs

- Home: `http://localhost:8080/student-registration/`
- Registration: `http://localhost:8080/student-registration/register`
- Admin management: `http://localhost:8080/student-registration/admin`
- Course enrollment: `http://localhost:8080/student-registration/enroll`
- Reports: `http://localhost:8080/student-registration/reports`

 Report Usage

Visit `/reports` to see report filters. Available report types:

- `studentsBySemester`
- `studentsByDepartmentSemester`
- `studentsByCourseSemester`
- `coursesByDepartmentSemester`
- `coursesByStudent`



Notes

- The database schema supports academic units, semesters, teachers, course definitions, student registrations, and enrolled student courses.
- Tutors and assistants are stored for each enrolled course, matching the assignment requirement.
- If required, you can extend the application with additional query parameters or JSP pages for search and filtering.

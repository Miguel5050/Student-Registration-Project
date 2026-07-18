<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.auca.registration.model.Student" %>
<%@ page import="com.auca.registration.model.CourseDefinition" %>
<%@ page import="com.auca.registration.model.Teacher" %>
<%@ page import="com.auca.registration.model.Semester" %>
<%@ page import="com.auca.registration.model.ReportRow" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Course Enrollment</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        fieldset { margin-bottom: 24px; }
        label { display: block; margin: 8px 0 2px; }
        select, input { width: 100%; padding: 6px; margin-bottom: 12px; }
        button { padding: 8px 16px; }
        table { border-collapse: collapse; width: 100%; margin-top: 20px; }
        th, td { border: 1px solid #ccc; padding: 8px; }
        th { background: #f4f4f4; }
    </style>
</head>
<body>
<h1>Course Enrollment</h1>
<a href="../index.jsp">Home</a>
<form action="${pageContext.request.contextPath}/enroll" method="post">
    <fieldset>
        <legend>Enroll student in course</legend>
        <label for="studentRegNo">Student</label>
        <select id="studentRegNo" name="studentRegNo" required>
            <option value="">Choose student</option>
            <%
                List<Student> students = (List<Student>) request.getAttribute("students");
                if (students != null) {
                    for (Student student : students) {
            %>
            <option value="<%= student.getRegNo() %>"><%= student.getRegNo() %> - <%= student.getFirstName() %> <%= student.getLastName() %></option>
            <%
                    }
                }
            %>
        </select>

        <label for="courseCode">Course</label>
        <select id="courseCode" name="courseCode" required>
            <option value="">Choose course</option>
            <%
                List<CourseDefinition> courses = (List<CourseDefinition>) request.getAttribute("courses");
                if (courses != null) {
                    for (CourseDefinition course : courses) {
            %>
            <option value="<%= course.getCode() %>"><%= course.getCode() %> - <%= course.getName() %></option>
            <%
                    }
                }
            %>
        </select>

        <label for="semesterId">Semester</label>
        <select id="semesterId" name="semesterId" required>
            <option value="">Choose semester</option>
            <%
                List<Semester> semesters = (List<Semester>) request.getAttribute("semesters");
                if (semesters != null) {
                    for (Semester semester : semesters) {
            %>
            <option value="<%= semester.getId() %>"><%= semester.getId() %> - <%= semester.getName() %></option>
            <%
                    }
                }
            %>
        </select>

        <label for="tutorCode">Tutor</label>
        <select id="tutorCode" name="tutorCode" required>
            <option value="">Choose tutor</option>
            <%
                List<Teacher> teachers = (List<Teacher>) request.getAttribute("teachers");
                if (teachers != null) {
                    for (Teacher teacher : teachers) {
            %>
            <option value="<%= teacher.getCode() %>"><%= teacher.getCode() %> - <%= teacher.getNames() %></option>
            <%
                    }
                }
            %>
        </select>

        <label for="assistantCode">Assistant</label>
        <select id="assistantCode" name="assistantCode">
            <option value="">No assistant</option>
            <%
                if (teachers != null) {
                    for (Teacher teacher : teachers) {
            %>
            <option value="<%= teacher.getCode() %>"><%= teacher.getCode() %> - <%= teacher.getNames() %></option>
            <%
                    }
                }
            %>
        </select>

        <label for="credits">Credits</label>
        <input id="credits" name="credits" type="number" min="0" />
        <label for="results">Result</label>
        <input id="results" name="results" type="number" step="0.01" min="0" max="100" />

        <button type="submit">Save enrollment</button>
    </fieldset>
</form>

<h2>Current enrollments</h2>
<table>
    <thead>
    <tr>
        <th>Student reg</th>
        <th>Student name</th>
        <th>Course</th>
        <th>Course name</th>
        <th>Semester</th>
        <th>Tutor</th>
        <th>Assistant</th>
        <th>Credits</th>
        <th>Result</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<ReportRow> enrollments = (List<ReportRow>) request.getAttribute("enrollments");
        if (enrollments != null) {
            for (ReportRow row : enrollments) {
    %>
    <tr>
        <% for (String value : row.getColumns()) { %>
            <td><%= value %></td>
        <% } %>
    </tr>
    <%
            }
        }
    %>
    </tbody>
</table>
</body>
</html>

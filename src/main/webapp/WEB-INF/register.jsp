<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.auca.registration.model.Student" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Student Registration</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        th { background: #f4f4f4; }
        fieldset { margin-bottom: 20px; }
        label { display: block; margin: 6px 0 2px; }
        input { width: 100%; padding: 6px; }
        .column { display: inline-block; vertical-align: top; width: 48%; margin-right: 2%; }
    </style>
</head>
<body>
<h1>AUCA Student Registration</h1>
<form action="${pageContext.request.contextPath}/register" method="post">
    <fieldset>
        <legend>Register a new student</legend>
        <label for="regNo">Registration No</label>
        <input id="regNo" name="regNo" required />

        <label for="firstName">First name</label>
        <input id="firstName" name="firstName" required />

        <label for="lastName">Last name</label>
        <input id="lastName" name="lastName" required />

        <label for="dateOfBirth">Date of birth</label>
        <input id="dateOfBirth" name="dateOfBirth" type="date" required />

        <label for="departmentCode">Department code</label>
        <input id="departmentCode" name="departmentCode" required />

        <label for="semesterId">Semester</label>
        <select id="semesterId" name="semesterId" required>
            <option value="">Choose semester</option>
            <%
                java.util.List<com.auca.registration.model.Semester> semesters = (java.util.List<com.auca.registration.model.Semester>) request.getAttribute("semesters");
                if (semesters != null) {
                    for (com.auca.registration.model.Semester semester : semesters) {
            %>
            <option value="<%= semester.getId() %>"><%= semester.getName() %></option>
            <%
                    }
                }
            %>
        </select>

        <label for="registrationDate">Registration date</label>
        <input id="registrationDate" name="registrationDate" type="date" required value="<%= java.time.LocalDate.now() %>" />

        <button type="submit">Save student</button>
    </fieldset>
</form>

<h2>Registered students</h2>
<table>
    <thead>
    <tr>
        <th>Reg No</th>
        <th>First name</th>
        <th>Last name</th>
        <th>DOB</th>
        <th>Department</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<Student> students = (List<Student>) request.getAttribute("students");
        if (students != null) {
            for (Student student : students) {
    %>
    <tr>
        <td><%= student.getRegNo() %></td>
        <td><%= student.getFirstName() %></td>
        <td><%= student.getLastName() %></td>
        <td><%= student.getDateOfBirth() %></td>
        <td><%= student.getDepartmentCode() %></td>
    </tr>
    <%
            }
        }
    %>
    </tbody>
</table>
</body>
</html>

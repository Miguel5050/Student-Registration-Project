<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.auca.registration.model.Teacher" %>
<%@ page import="com.auca.registration.model.CourseDefinition" %>
<%@ page import="com.auca.registration.model.Semester" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Admin Management</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        fieldset { margin-bottom: 24px; }
        label { display: block; margin: 8px 0 2px; }
        input, select, textarea { width: 100%; padding: 6px; }
        table { border-collapse: collapse; width: 100%; margin-top: 12px; }
        th, td { border: 1px solid #ccc; padding: 8px; }
        th { background: #f4f4f4; }
    </style>
</head>
<body>
<h1>Admin Management</h1>
<a href="index.jsp">Home</a>

<fieldset>
    <legend>Create teacher</legend>
    <form action="${pageContext.request.contextPath}/admin" method="post">
        <input type="hidden" name="action" value="saveTeacher" />
        <label for="teacherCode">Teacher code</label>
        <input id="teacherCode" name="teacherCode" required />
        <label for="teacherName">Name</label>
        <input id="teacherName" name="teacherName" required />
        <label for="teacherQualification">Qualification</label>
        <input id="teacherQualification" name="teacherQualification" required />
        <button type="submit">Save teacher</button>
    </form>
    <h3>Teachers</h3>
    <table>
        <thead><tr><th>Code</th><th>Name</th><th>Qualification</th></tr></thead>
        <tbody>
        <%
            List<Teacher> teachers = (List<Teacher>) request.getAttribute("teachers");
            if (teachers != null) {
                for (Teacher teacher : teachers) {
        %>
        <tr>
            <td><%= teacher.getCode() %></td>
            <td><%= teacher.getNames() %></td>
            <td><%= teacher.getQualification() %></td>
        </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>
</fieldset>

<fieldset>
    <legend>Create course</legend>
    <form action="${pageContext.request.contextPath}/admin" method="post">
        <input type="hidden" name="action" value="saveCourse" />
        <label for="courseCode">Course code</label>
        <input id="courseCode" name="courseCode" required />
        <label for="courseName">Name</label>
        <input id="courseName" name="courseName" required />
        <label for="courseDescription">Description</label>
        <textarea id="courseDescription" name="courseDescription"></textarea>
        <label for="courseDepartmentCode">Department code</label>
        <input id="courseDepartmentCode" name="courseDepartmentCode" required />
        <button type="submit">Save course</button>
    </form>
    <h3>Courses</h3>
    <table>
        <thead><tr><th>Code</th><th>Name</th><th>Description</th><th>Department</th></tr></thead>
        <tbody>
        <%
            List<CourseDefinition> courses = (List<CourseDefinition>) request.getAttribute("courses");
            if (courses != null) {
                for (CourseDefinition course : courses) {
        %>
        <tr>
            <td><%= course.getCode() %></td>
            <td><%= course.getName() %></td>
            <td><%= course.getDescription() %></td>
            <td><%= course.getDepartmentCode() %></td>
        </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>
</fieldset>

<fieldset>
    <legend>Create semester</legend>
    <form action="${pageContext.request.contextPath}/admin" method="post">
        <input type="hidden" name="action" value="saveSemester" />
        <label for="semesterId">Semester id</label>
        <input id="semesterId" name="semesterId" required />
        <label for="semesterName">Name</label>
        <input id="semesterName" name="semesterName" required />
        <label for="semesterStartDate">Start date</label>
        <input id="semesterStartDate" name="semesterStartDate" type="date" required />
        <label for="semesterEndDate">End date</label>
        <input id="semesterEndDate" name="semesterEndDate" type="date" required />
        <button type="submit">Save semester</button>
    </form>
    <h3>Semesters</h3>
    <table>
        <thead><tr><th>ID</th><th>Name</th><th>Start</th><th>End</th></tr></thead>
        <tbody>
        <%
            List<Semester> semesters = (List<Semester>) request.getAttribute("semesters");
            if (semesters != null) {
                for (Semester semester : semesters) {
        %>
        <tr>
            <td><%= semester.getId() %></td>
            <td><%= semester.getName() %></td>
            <td><%= semester.getStartDate() %></td>
            <td><%= semester.getEndDate() %></td>
        </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>
</fieldset>
</body>
</html>

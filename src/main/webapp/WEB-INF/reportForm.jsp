<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Report Filters</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        label { display: block; margin: 8px 0 2px; }
        select, input { width: 100%; padding: 6px; margin-bottom: 12px; }
        button { padding: 8px 16px; }
        .nav { margin-bottom: 20px; }
    </style>
</head>
<body>
<h1>Report Filters</h1>
<div class="nav">
    <a href="../index.jsp">Home</a>
</div>
<form action="reports" method="get">
    <label for="type">Report type</label>
    <select id="type" name="type" required onchange="onTypeChange()">
        <option value="">Choose report</option>
        <option value="studentsBySemester">Students per semester</option>
        <option value="studentsByDepartmentSemester">Students per department and semester</option>
        <option value="studentsByCourseSemester">Students per course and semester</option>
        <option value="coursesByDepartmentSemester">Courses per department and semester</option>
        <option value="coursesByStudent">Courses per student</option>
    </select>

    <div id="semesterField" style="display:none;">
        <label for="semesterId">Semester id</label>
        <input id="semesterId" name="semesterId" />
    </div>
    <div id="departmentField" style="display:none;">
        <label for="departmentCode">Department code</label>
        <input id="departmentCode" name="departmentCode" />
    </div>
    <div id="courseField" style="display:none;">
        <label for="courseCode">Course code</label>
        <input id="courseCode" name="courseCode" />
    </div>
    <div id="studentField" style="display:none;">
        <label for="studentRegNo">Student reg no</label>
        <input id="studentRegNo" name="studentRegNo" />
    </div>
    <button type="submit">Run report</button>
</form>
<script>
    function onTypeChange() {
        var type = document.getElementById('type').value;
        document.getElementById('semesterField').style.display = 'none';
        document.getElementById('departmentField').style.display = 'none';
        document.getElementById('courseField').style.display = 'none';
        document.getElementById('studentField').style.display = 'none';

        if (type === 'studentsBySemester') {
            document.getElementById('semesterField').style.display = 'block';
        } else if (type === 'studentsByDepartmentSemester') {
            document.getElementById('departmentField').style.display = 'block';
            document.getElementById('semesterField').style.display = 'block';
        } else if (type === 'studentsByCourseSemester') {
            document.getElementById('courseField').style.display = 'block';
            document.getElementById('semesterField').style.display = 'block';
        } else if (type === 'coursesByDepartmentSemester') {
            document.getElementById('departmentField').style.display = 'block';
            document.getElementById('semesterField').style.display = 'block';
        } else if (type === 'coursesByStudent') {
            document.getElementById('studentField').style.display = 'block';
        }
    }
</script>
</body>
</html>

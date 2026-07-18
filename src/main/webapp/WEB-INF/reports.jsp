<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.auca.registration.model.ReportRow" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Reports</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; }
        th { background: #f4f4f4; }
        .error { color: red; }
    </style>
</head>
<body>
<h1>Reports</h1>
<% String[] headers = (String[]) request.getAttribute("headers"); %>
<% List<ReportRow> rows = (List<ReportRow>) request.getAttribute("rows"); %>
<% String error = (String) request.getAttribute("error"); %>
<% if (error != null) { %>
    <div class="error"><%= error %></div>
<% } else if (rows != null) { %>
    <table>
        <thead>
        <tr>
            <% for (String header : headers) { %>
                <th><%= header %></th>
            <% } %>
        </tr>
        </thead>
        <tbody>
        <% for (ReportRow row : rows) { %>
            <tr>
                <% for (String column : row.getColumns()) { %>
                    <td><%= column %></td>
                <% } %>
            </tr>
        <% } %>
        </tbody>
    </table>
<% } else { %>
    <p>Select a report using query parameters.</p>
<% } %>
</body>
</html>

package com.auca.registration.servlet;

import com.auca.registration.dao.ReportDao;
import com.auca.registration.model.ReportRow;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ReportServlet", urlPatterns = {"/reports"})
public class ReportServlet extends HttpServlet {

    private final ReportDao reportDao = new ReportDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String type = request.getParameter("type");
        try {
            if (type == null || type.isBlank()) {
                request.getRequestDispatcher("/WEB-INF/reportForm.jsp").forward(request, response);
                return;
            }

            List<ReportRow> rows;
            String[] headers;
            switch (type) {
                case "studentsBySemester":
                    headers = new String[]{"Reg No", "First Name", "Last Name", "Department"};
                    rows = reportDao.findStudentsBySemester(request.getParameter("semesterId"));
                    break;
                case "studentsByDepartmentSemester":
                    headers = new String[]{"Reg No", "First Name", "Last Name", "Department"};
                    rows = reportDao.findStudentsByDepartmentAndSemester(request.getParameter("departmentCode"), request.getParameter("semesterId"));
                    break;
                case "studentsByCourseSemester":
                    headers = new String[]{"Reg No", "First Name", "Last Name", "Course"};
                    rows = reportDao.findStudentsByCourseAndSemester(request.getParameter("courseCode"), request.getParameter("semesterId"));
                    break;
                case "coursesByDepartmentSemester":
                    headers = new String[]{"Course Code", "Course Name", "Semester", "Tutor", "Assistant"};
                    rows = reportDao.findCoursesByDepartmentAndSemester(request.getParameter("departmentCode"), request.getParameter("semesterId"));
                    break;
                case "coursesByStudent":
                    headers = new String[]{"Course Code", "Semester", "Tutor", "Assistant"};
                    rows = reportDao.findCoursesByStudent(request.getParameter("studentRegNo"));
                    break;
                default:
                    request.setAttribute("error", "Unknown report type");
                    request.getRequestDispatcher("/WEB-INF/reports.jsp").forward(request, response);
                    return;
            }
            request.setAttribute("headers", headers);
            request.setAttribute("rows", rows);
            request.getRequestDispatcher("/WEB-INF/reports.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

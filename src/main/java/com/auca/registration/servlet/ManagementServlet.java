package com.auca.registration.servlet;

import com.auca.registration.dao.CourseDefinitionDao;
import com.auca.registration.dao.SemesterDao;
import com.auca.registration.dao.TeacherDao;
import com.auca.registration.model.CourseDefinition;
import com.auca.registration.model.Semester;
import com.auca.registration.model.Teacher;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(name = "ManagementServlet", urlPatterns = {"/admin"})
public class ManagementServlet extends HttpServlet {

    private final TeacherDao teacherDao = new TeacherDao();
    private final CourseDefinitionDao courseDefinitionDao = new CourseDefinitionDao();
    private final SemesterDao semesterDao = new SemesterDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Teacher> teachers = teacherDao.findAll();
            List<CourseDefinition> courses = courseDefinitionDao.findAll();
            List<Semester> semesters = semesterDao.findAll();
            request.setAttribute("teachers", teachers);
            request.setAttribute("courses", courses);
            request.setAttribute("semesters", semesters);
            request.getRequestDispatcher("/WEB-INF/admin.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String action = request.getParameter("action");
            if ("saveTeacher".equals(action)) {
                Teacher teacher = new Teacher(
                        request.getParameter("teacherCode"),
                        request.getParameter("teacherName"),
                        request.getParameter("teacherQualification")
                );
                teacherDao.save(teacher);
            } else if ("saveCourse".equals(action)) {
                CourseDefinition course = new CourseDefinition(
                        request.getParameter("courseCode"),
                        request.getParameter("courseName"),
                        request.getParameter("courseDescription"),
                        request.getParameter("courseDepartmentCode")
                );
                courseDefinitionDao.save(course);
            } else if ("saveSemester".equals(action)) {
                Semester semester = new Semester(
                        request.getParameter("semesterId"),
                        request.getParameter("semesterName"),
                        LocalDate.parse(request.getParameter("semesterStartDate")),
                        LocalDate.parse(request.getParameter("semesterEndDate"))
                );
                semesterDao.save(semester);
            }
            response.sendRedirect(request.getContextPath() + "/admin");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

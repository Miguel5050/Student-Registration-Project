package com.auca.registration.servlet;

import com.auca.registration.dao.CourseDefinitionDao;
import com.auca.registration.dao.SemesterDao;
import com.auca.registration.dao.StudentCourseDao;
import com.auca.registration.dao.StudentDao;
import com.auca.registration.dao.TeacherDao;
import com.auca.registration.model.StudentCourse;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet(name = "EnrollmentServlet", urlPatterns = {"/enroll"})
public class EnrollmentServlet extends HttpServlet {

    private final StudentDao studentDao = new StudentDao();
    private final CourseDefinitionDao courseDefinitionDao = new CourseDefinitionDao();
    private final TeacherDao teacherDao = new TeacherDao();
    private final SemesterDao semesterDao = new SemesterDao();
    private final StudentCourseDao studentCourseDao = new StudentCourseDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setAttribute("students", studentDao.findAll());
            request.setAttribute("courses", courseDefinitionDao.findAll());
            request.setAttribute("teachers", teacherDao.findAll());
            request.setAttribute("semesters", semesterDao.findAll());
            request.setAttribute("enrollments", studentCourseDao.findAll());
            request.getRequestDispatcher("/WEB-INF/enroll.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String studentRegNo = request.getParameter("studentRegNo");
            String courseCode = request.getParameter("courseCode");
            String semesterId = request.getParameter("semesterId");
            String tutorCode = request.getParameter("tutorCode");
            String assistantCode = request.getParameter("assistantCode");
            String creditsValue = request.getParameter("credits");
            String resultsValue = request.getParameter("results");

            StudentCourse course = new StudentCourse();
            course.setStudentId(studentRegNo);
            course.setCourseCode(courseCode);
            course.setSemesterId(semesterId);
            course.setTutorCode(tutorCode);
            course.setAssistantCode(assistantCode);
            course.setCredits(creditsValue == null || creditsValue.isBlank() ? null : Integer.valueOf(creditsValue));
            course.setResults(resultsValue == null || resultsValue.isBlank() ? null : new BigDecimal(resultsValue));

            studentCourseDao.save(course);
            response.sendRedirect(request.getContextPath() + "/enroll");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

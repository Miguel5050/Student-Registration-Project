package com.auca.registration.servlet;

import com.auca.registration.dao.StudentDao;
import com.auca.registration.dao.SemesterDao;
import com.auca.registration.dao.StudentRegistrationDao;
import com.auca.registration.model.Semester;
import com.auca.registration.model.Student;
import com.auca.registration.model.StudentRegistration;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(name = "RegistrationServlet", urlPatterns = {"/register"})
public class RegistrationServlet extends HttpServlet {

    private final StudentDao studentDao = new StudentDao();
    private final StudentRegistrationDao registrationDao = new StudentRegistrationDao();
    private final SemesterDao semesterDao = new SemesterDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Student> students = studentDao.findAll();
            List<Semester> semesters = semesterDao.findAll();
            request.setAttribute("students", students);
            request.setAttribute("semesters", semesters);
            request.getRequestDispatcher("/WEB-INF/register.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String regNo = request.getParameter("regNo");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            LocalDate dateOfBirth = LocalDate.parse(request.getParameter("dateOfBirth"));
            String departmentCode = request.getParameter("departmentCode");
            String semesterId = request.getParameter("semesterId");
            LocalDate registrationDate = LocalDate.parse(request.getParameter("registrationDate"));

            Student student = new Student(regNo, firstName, lastName, dateOfBirth, departmentCode);
            if (studentDao.findByRegNo(regNo) == null) {
                studentDao.save(student);
            }

            StudentRegistration registration = new StudentRegistration(regNo, registrationDate, departmentCode, semesterId);
            registrationDao.save(registration);

            response.sendRedirect(request.getContextPath() + "/register");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

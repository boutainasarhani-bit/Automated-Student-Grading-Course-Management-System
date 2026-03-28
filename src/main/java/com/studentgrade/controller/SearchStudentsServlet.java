package com.studentgrade.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.studentgrade.bean.EnrolledStudentBean;
import com.studentgrade.dao.CourseEnrollmentDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class SearchStudentsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private CourseEnrollmentDao enrollDao;
    
    
    @Override
    public void init() throws ServletException {
    
    	// TODO Auto-generated method stub
    	super.init();
    	try {
    		enrollDao = new CourseEnrollmentDao();
    	}catch(Exception e) {
    		throw new ServletException("failed to initilize enrollDao for student : " , e);
    	}
    	
    
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int courseId = 0;
        String keyword = null;
        try {
            courseId = Integer.parseInt(request.getParameter("courseId"));
            keyword = request.getParameter("keyword");
            System.out.println("Searching students for courseId=" + courseId + " keyword=" + keyword);
        } catch (Exception e) {
            e.printStackTrace();
        }

        List<EnrolledStudentBean> students = new ArrayList<>();
        try {
            students = enrollDao.searchDepartmentStudents(courseId, keyword);
            System.out.println("Found students: " + students.size());
        } catch (SQLException e) {
            e.printStackTrace();  
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Database error occurred\"}");
            return;
        }

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.print(new Gson().toJson(students));
        out.flush();
    }

}

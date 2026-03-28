package com.studentgrade.studentdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.connection.MySQLconnection;

public class StudentCourseDao {
	
	
	// Get all courses a student is enrolled in, with teacher info
	public List<Course> getCoursesByStudentId(int studentId) {
	    List<Course> courses = new ArrayList<>();
	    String sql = "SELECT c.course_id, c.course_name, c.course_code, c.semester, c.department, " +
	             "u.full_name AS teacher_name, c.course_image, c.update_at, " +
	             "c.credits, c.course_duration, c.dept_specific_label, c.dept_specific_value " +
	             "FROM course c " +
	             "JOIN course_enrollment ce ON c.course_id = ce.course_id " +
	             "JOIN user u ON c.teacher_id = u.user_id " +
	             "WHERE ce.student_id = ? AND ce.status = 'active' " +
	             "ORDER BY c.update_at DESC";

	    try (Connection conn = new MySQLconnection().getCnn();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, studentId);
	        ResultSet rs = pstmt.executeQuery();
	        while (rs.next()) {
	            Course course = new Course();
	            course.setCourseId(rs.getInt("course_id"));
	            course.setCourseName(rs.getString("course_name"));
	            course.setCourseCode(rs.getString("course_code"));
	            course.setSemester(rs.getString("semester"));
	            course.setDepartment(rs.getString("department"));
	            course.setTeacherName(rs.getString("teacher_name"));
	            course.setCourseImage(rs.getString("course_image"));
	            course.setUpdateAt(rs.getTimestamp("update_at"));

	            course.setCredits(rs.getInt("credits"));
	            course.setCourseDuration(rs.getString("course_duration"));
	            course.setDeptSpecificLabel(rs.getString("dept_specific_label"));
	            course.setDeptSpecificValue(rs.getString("dept_specific_value"));

	            courses.add(course);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return courses;
	}

	// Count total courses student is enrolled in
	public int countCoursesByStudentId(int studentId) {
	    String sql = "SELECT COUNT(*) FROM course_enrollment WHERE student_id = ? AND status = 'active'";
	    try (Connection conn = new MySQLconnection().getCnn();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, studentId);
	        ResultSet rs = pstmt.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return 0;
	}

	// Count total active courses a student is enrolled in
	public int countEnrolledCourses(int studentId) {
	    String sql = "SELECT COUNT(*) FROM course_enrollment WHERE student_id = ? AND status = 'active'";
	    try (Connection conn = new MySQLconnection().getCnn();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, studentId);
	        ResultSet rs = pstmt.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return 0;
	}


}

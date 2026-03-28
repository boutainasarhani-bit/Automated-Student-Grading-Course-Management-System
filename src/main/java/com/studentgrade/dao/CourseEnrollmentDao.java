

package com.studentgrade.dao;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.EnrolledStudentBean;
import com.studentgrade.bean.User;
import com.studentgrade.connection.MySQLconnection;




public class CourseEnrollmentDao {


	public int countActiveStudents(int courseId) throws SQLException {

		String sql = "SELECT COUNT(*) FROM course_enrollment WHERE course_id = ? AND status = 'active'";
		int count = 0;

		try (Connection conn = new MySQLconnection().getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {


			pstmt.setInt(1, courseId);
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {


				count = rs.getInt(1);

			}

		}

		return count;

	}



	public boolean addStudent(int courseId, int studentId) throws SQLException {

		if (countActiveStudents(courseId) >= 35) {


			throw new SQLException("Max 35 students allowed");

		}

		String sql = "INSERT INTO course_enrollment (course_id, student_id, enrollment_date, status) VALUES (?, ?, NOW(), 'active')";

		try (Connection conn = new MySQLconnection().getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {


			pstmt.setInt(1, courseId);
			pstmt.setInt(2, studentId);
			return pstmt.executeUpdate() > 0;

		}

	}



	public boolean dropStudent(int courseId, int studentId) throws SQLException {

		String sql = "UPDATE course_enrollment SET status = 'dropped' WHERE course_id = ? AND student_id = ?";

		try (Connection conn = new MySQLconnection().getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {


			pstmt.setInt(1, courseId);
			pstmt.setInt(2, studentId);
			return pstmt.executeUpdate() > 0;

		}

	}

//	public List<EnrolledStudentBean> getStudentsByCourse(int courseId, String department, String semester) {
//	    List<EnrolledStudentBean> students = new ArrayList<>();
//
//	    String sql = "SELECT u.user_id, u.full_name, u.email, u.phone_number, u.gender, " +
//	                 "e.enrollment_date, e.status " +
//	                 "FROM user u " +
//	                 "JOIN course_enrollment e ON u.user_id = e.student_id " +
//	                 "JOIN course c ON e.course_id = c.course_id " +
//	                 "WHERE e.course_id = ? " +
//	                 "AND u.department = ? " +
//	                 "AND c.semester = ? " +
//	                 "AND e.status = 'active'";
//
//	    try (Connection conn = new MySQLconnection().getCnn();
//	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//	        pstmt.setInt(1, courseId);
//	        pstmt.setString(2, department);
//	        pstmt.setString(3, semester);
//
//	        ResultSet rs = pstmt.executeQuery();
//	        System.out.println("DEBUG DAO: courseId=" + courseId + ", department=" + department + ", semester=" + semester);
//	        System.out.println("DEBUG DAO: PreparedStatement = " + pstmt);
//
//	        while (rs.next()) {
//	            // Create User 
//	            System.out.println("DEBUG DAO: Fetched student = " + rs.getString("full_name") + ", email = " + rs.getString("email"));
//
//	            User student = new User();
//	            student.setUserId(rs.getInt("user_id"));
//	            student.setFullName(rs.getString("full_name"));
//	            student.setEmail(rs.getString("email"));
//	            student.setPhoneNumber(rs.getString("phone_number"));
//	            student.setGender(rs.getString("gender"));
//
//	            // Get enrollment info
//	            String enrollmentDate = rs.getTimestamp("enrollment_date").toString();
//	            String status = rs.getString("status");
//
//	            EnrolledStudentBean enrolledStudent = new EnrolledStudentBean(
//	            	    student.getUserId(),
//	            	    student.getFullName(),
//	            	    student.getEmail(),
//	            	    student,            
//	            	    enrollmentDate,
//	            	    status
//	            	);
//
//
//	            students.add(enrolledStudent);
//	        }
//
//	    } catch (SQLException e) {
//	        e.printStackTrace();
//	    }
//
//	    return students;
//	}

	public List<EnrolledStudentBean> getStudentsByCourseForTeacher(int courseId,  int teacherId) {
	    List<EnrolledStudentBean> students = new ArrayList<>();

	    String sql = "SELECT * FROM active_course_students WHERE course_id = ? AND teacher_id = ?";


	    try (Connection conn = new MySQLconnection().getCnn();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	    	pstmt.setInt(1, courseId);
	    	pstmt.setInt(2, teacherId);


	        ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {
	            User student = new User();
	            student.setUserId(rs.getInt("user_id"));
	            student.setFullName(rs.getString("full_name"));
	            student.setEmail(rs.getString("email"));
	            student.setPhoneNumber(rs.getString("phone_number"));
	            student.setGender(rs.getString("gender"));

	            EnrolledStudentBean enrolledStudent = new EnrolledStudentBean(
	                student.getUserId(),
	                student.getFullName(),
	                student.getEmail(),
	                student,
	                rs.getTimestamp("enrollment_date").toString(),
	                rs.getString("status")
	            );

	            students.add(enrolledStudent);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return students;
	}


	public void autoAssignCoursesToStudent(int studentId, String department) throws SQLException {

		String fetchCoursesSql = "SELECT course_id FROM course WHERE department = ?";

		String insertEnrollSql = """
				    INSERT INTO course_enrollment (student_id, course_id, enrollment_date, status)
				    VALUES (?, ?, NOW(), 'active')
				""";

		try (Connection conn = new MySQLconnection().getCnn()) {


			PreparedStatement fetchStmt = conn.prepareStatement(fetchCoursesSql);
			fetchStmt.setString(1, department);
			ResultSet rs = fetchStmt.executeQuery();

			PreparedStatement insertStmt = conn.prepareStatement(insertEnrollSql);

			while (rs.next()) {


				int courseId = rs.getInt("course_id");

				insertStmt.setInt(1, studentId);
				insertStmt.setInt(2, courseId);
				insertStmt.executeUpdate();

			}

		}

	}
	
	
	
	


	public List<EnrolledStudentBean> searchDepartmentStudents(int courseId, String keyword) throws SQLException {
	    List<EnrolledStudentBean> students = new ArrayList<>();
	    if (keyword == null) keyword = "";

	    String sql = "SELECT u.user_id, u.full_name, u.email " +
	                 "FROM user u " +
	                 "WHERE u.role = 'student' " +
	                 "AND u.department = (SELECT c.department FROM course c WHERE c.course_id = ?) " +
	                 "AND u.user_id NOT IN (SELECT e.student_id FROM course_enrollment e) " +
	                 "AND (u.full_name LIKE ? OR u.email LIKE ? OR CONVERT(u.user_id, CHAR) LIKE ?) " +
	                 "LIMIT 10";

	    try (Connection conn = new MySQLconnection().getCnn();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        String searchPattern = "%" + keyword + "%";
	        pstmt.setInt(1, courseId);
	        pstmt.setString(2, searchPattern);
	        pstmt.setString(3, searchPattern);
	        pstmt.setString(4, searchPattern);

	        ResultSet rs = pstmt.executeQuery();
	        while (rs.next()) {
	            int studentId = rs.getInt("user_id");
	            String fullName = rs.getString("full_name");
	            String email = rs.getString("email");

	            students.add(new EnrolledStudentBean(studentId, fullName, email, null, null, null));
	        }
	    } catch (SQLException ex) {
	        System.err.println("SQL Exception in searchDepartmentStudents: " + ex.getMessage());
	        ex.printStackTrace();
	        throw ex; // propagate to servlet
	    }

	    return students;
	}





}
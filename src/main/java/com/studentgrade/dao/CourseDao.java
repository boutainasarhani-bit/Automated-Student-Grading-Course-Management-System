package com.studentgrade.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.connection.MySQLconnection;

public class CourseDao {

	public boolean addCourse(Course course) {
		String sql = "INSERT INTO course (department, course_code, course_name, credits, semester, course_duration, dept_specific_value, dept_specific_label, teacher_id, course_image) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, course.getDepartment());
			pstmt.setString(2, course.getCourseCode());
			pstmt.setString(3, course.getCourseName());
			pstmt.setInt(4, course.getCredits());
			pstmt.setString(5, course.getSemester());
			pstmt.setString(6, course.getCourseDuration());
			pstmt.setString(7, course.getDeptSpecificValue());
			pstmt.setString(8, course.getDeptSpecificLabel());
			pstmt.setInt(9, course.getTeacherId());
			pstmt.setString(10, course.getCourseImage());

			return pstmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean isCourseCodeDuplicate(String courseCode, String department) {
		String sql = "SELECT 1 FROM course WHERE course_code = ? AND department = ?";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, courseCode);
			pstmt.setString(2, department);
			ResultSet rs = pstmt.executeQuery();

			return rs.next();

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Course> getCoursesByTeacherId(int teacherId) {
		List<Course> courses = new ArrayList<>();
		String sql = "SELECT * FROM course WHERE teacher_id = ? ORDER BY create_at DESC";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, teacherId);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				Course course = new Course();
				course.setCourseId(rs.getInt("course_id"));
				course.setDepartment(rs.getString("department"));
				course.setCourseCode(rs.getString("course_code"));
				course.setCourseName(rs.getString("course_name"));
				course.setCredits(rs.getInt("credits"));
				course.setSemester(rs.getString("semester"));
				course.setCourseDuration(rs.getString("course_duration"));
				course.setDeptSpecificValue(rs.getString("dept_specific_value"));
				course.setDeptSpecificLabel(rs.getString("dept_specific_label"));
				course.setTeacherId(rs.getInt("teacher_id"));
				course.setCreateAt(rs.getTimestamp("create_at"));
				course.setUpdateAt(rs.getTimestamp("update_at"));
				course.setCourseImage(rs.getString("course_image"));

				courses.add(course);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return courses;
	}

	public Course getCourseById(int courseId) {
		String sql = "SELECT * FROM course WHERE course_id = ?";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, courseId);
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				Course course = new Course();
				course.setCourseId(rs.getInt("course_id"));
				course.setDepartment(rs.getString("department"));
				course.setCourseCode(rs.getString("course_code"));
				course.setCourseName(rs.getString("course_name"));
				course.setCredits(rs.getInt("credits"));
				course.setSemester(rs.getString("semester"));
				course.setCourseDuration(rs.getString("course_duration"));
				course.setDeptSpecificValue(rs.getString("dept_specific_value"));
				course.setDeptSpecificLabel(rs.getString("dept_specific_label"));
				course.setTeacherId(rs.getInt("teacher_id"));
				course.setCreateAt(rs.getTimestamp("create_at"));
				course.setUpdateAt(rs.getTimestamp("update_at"));

				return course;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public boolean deleteCourse(int courseId) {
		String sql = "DELETE FROM course WHERE course_id = ?";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, courseId);
			return pstmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	

    public int countCoursesByTeacherId(int teacherId) {
        String sql = "SELECT COUNT(*) FROM course WHERE teacher_id = ?";
        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, teacherId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int countStudentsByTeacherId(int teacherId) {
        int count = 0;
        String sql = "SELECT COUNT(DISTINCT ce.student_id) "
                   + "FROM course_enrollment ce "
                   + "JOIN course c ON ce.course_id = c.course_id "
                   + "WHERE c.teacher_id = ?";
        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
    
    
    
    
    
    public List<Course> dashboardgetCoursesByTeacherId(int teacherId) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT c.course_id, c.course_name, c.update_at, c.course_image, " +
                     "       (SELECT COUNT(*) FROM course_enrollment ce WHERE ce.course_id = c.course_id) AS student_count " +
                     "FROM course c " +
                     "WHERE c.teacher_id = ? " +
                     "ORDER BY c.update_at DESC";

        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, teacherId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("course_id"));
                course.setCourseName(rs.getString("course_name"));
                course.setStudentCount(rs.getInt("student_count"));
                course.setUpdateAt(rs.getTimestamp("update_at"));
                course.setCourseImage(rs.getString("course_image"));
                courses.add(course);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return courses;
    }


}
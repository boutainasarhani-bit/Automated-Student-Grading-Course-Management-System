

package com.studentgrade.studentdao;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.CourseResources;
import com.studentgrade.connection.MySQLconnection;



public class StudentEnrollCourseDao {

	private final MySQLconnection db = new MySQLconnection();



	public boolean isStudentEnrolled(int courseId, int studentId) throws SQLException {

		String sql = """
				    SELECT 1 FROM course_enrollment
				    WHERE course_id = ? AND student_id = ? AND status = 'active'
				""";

		try (Connection conn = db.getCnn(); PreparedStatement ps = conn.prepareStatement(sql)) {


			ps.setInt(1, courseId);
			ps.setInt(2, studentId);

			return ps.executeQuery().next();

		}

	}



	public Course getCourseById(int courseId) throws SQLException {

		String sql = "SELECT * FROM course WHERE course_id = ?";

		try (Connection conn = db.getCnn(); PreparedStatement ps = conn.prepareStatement(sql)) {


			ps.setInt(1, courseId);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {


				Course c = new Course();
				c.setCourseId(rs.getInt("course_id"));
				c.setCourseName(rs.getString("course_name"));
				c.setCourseCode(rs.getString("course_code"));
				c.setDepartment(rs.getString("department"));
				c.setSemester(rs.getString("semester"));
				c.setCredits(rs.getInt("credits"));
				return c;

			}

		}

		return null;

	}



	public List<CourseResources> getResourcesByCourse(int courseId) throws SQLException {

		List<CourseResources> list = new ArrayList<>();

		String sql = """
				    SELECT resource_id, resource_name, resource_type,
				           file_path, link_url, file_size, description, upload_date
				    FROM course_resources
				    WHERE course_id = ?
				    ORDER BY upload_date DESC
				""";

		try (Connection conn = db.getCnn(); PreparedStatement ps = conn.prepareStatement(sql)) {


			ps.setInt(1, courseId);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {


				list.add(new CourseResources(rs.getInt("resource_id"), rs.getString("resource_name"),
						rs.getString("resource_type"), rs.getString("file_path"), rs.getString("link_url"),
						rs.getLong("file_size"), rs.getString("description"), rs.getString("upload_date")));

			}

		}

		return list;

	}




}

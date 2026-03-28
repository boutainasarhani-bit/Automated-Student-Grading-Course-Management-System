package com.studentgrade.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.CourseResources;
import com.studentgrade.connection.MySQLconnection;


public class CourseResourcesDao {


	public boolean uploadResource(int courseId, int teacherId, String resourceName, String resourceType,
			String filePath, String linkUrl, long fileSize, String description) throws SQLException {
		String sql = """
				    INSERT INTO course_resources
				    (course_id, teacher_id, resource_name, resource_type, file_path, link_url, file_size, description)
				    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
				""";
		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {


			pstmt.setInt(1, courseId);
			pstmt.setInt(2, teacherId);
			pstmt.setString(3, resourceName);
			pstmt.setString(4, resourceType);
			pstmt.setString(5, filePath);
			pstmt.setString(6, linkUrl);
			pstmt.setLong(7, fileSize);
			pstmt.setString(8, description);

			int rowsInserted = pstmt.executeUpdate();
			return rowsInserted > 0;
		}
	}


	public List<CourseResources> getCourseResources(int courseId) throws SQLException {
		String sql = """
				    SELECT resource_id, resource_name, resource_type, file_path, link_url,
				           file_size, description, upload_date
				    FROM course_resources
				    WHERE course_id = ?
				    ORDER BY upload_date DESC
				""";

		List<CourseResources> resources = new ArrayList<>();

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {


			pstmt.setInt(1, courseId);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					CourseResources resource = new CourseResources(rs.getInt("resource_id"),
							rs.getString("resource_name"), rs.getString("resource_type"), rs.getString("file_path"),
							rs.getString("link_url"), rs.getLong("file_size"), rs.getString("description"),
							rs.getString("upload_date"));
					resources.add(resource);
				}
			}
		}
		return resources;
	}


	public boolean editResource(int resourceId, String newName, String newDescription) throws SQLException {
		String sql = "UPDATE course_resources SET resource_name = ?, description = ? WHERE resource_id = ?";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, newName);
			pstmt.setString(2, newDescription);
			pstmt.setInt(3, resourceId);

			int rowsUpdated = pstmt.executeUpdate();
			return rowsUpdated > 0;
		}
	}


	public boolean deleteResource(int resourceId) throws SQLException {
		String sql = "DELETE FROM course_resources WHERE resource_id = ?";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, resourceId);
			int rowsDeleted = pstmt.executeUpdate();
			return rowsDeleted > 0;
		}
	}
}
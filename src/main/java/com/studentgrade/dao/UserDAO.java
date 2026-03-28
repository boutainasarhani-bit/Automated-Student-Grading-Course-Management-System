package com.studentgrade.dao;

import com.studentgrade.bean.User;
import com.studentgrade.connection.MySQLconnection;

import java.sql.*;

import org.mindrot.jbcrypt.BCrypt;

public class UserDAO {
	public boolean register(User user) throws SQLException {
		String sql = "INSERT INTO `user` (full_name, email,  password, role,  phone_number, gender , create_at , department) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, user.getFullName());
			pstmt.setString(2, user.getEmail());

			pstmt.setString(3, user.getPassword());
			pstmt.setString(4, user.getRole());
			pstmt.setString(5, user.getPhoneNumber());
			pstmt.setString(6, user.getGender());
			pstmt.setTimestamp(7, user.getCreate_at());
			pstmt.setString(8,  user.getDepartment());

			int rowsAffected = pstmt.executeUpdate();
			return rowsAffected > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public User login(User user) throws SQLException {
		String sql = "SELECT user_id , full_name, email, password, role, phone_number , gender , create_at , department ,  profile_image FROM `user` WHERE email = ?";

		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, user.getEmail());
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {

				String savedHasedPassword = rs.getString("password");
				String planedpassword = user.getPassword().trim();

				boolean isValidPass = BCrypt.checkpw(planedpassword, savedHasedPassword);
				if (isValidPass) {
					User userlogin = new User();
					userlogin.setUserId(rs.getInt("user_id"));
					userlogin.setFullName(rs.getString("full_name"));
					userlogin.setEmail(rs.getString("email"));

					userlogin.setRole(rs.getString("role"));
					userlogin.setPhoneNumber(rs.getString("phone_number"));
					userlogin.setGender(rs.getString("gender"));
					userlogin.setCreate_at(rs.getTimestamp("create_at"));
					userlogin.setDepartment(rs.getString("department"));
					userlogin.setProfileImage(rs.getString("profile_image"));
					return userlogin;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}



	public boolean existsByEmail(String email) throws SQLException {
		String sql = "SELECT user_id , full_name , email password FROM `user` WHERE email = ?";
		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, email);
			try (ResultSet rs = pstmt.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	public int getUserIdByEmail(String email) throws SQLException {
	    String sql = "SELECT user_id FROM user WHERE email = ?";
	    MySQLconnection DBConnection = new MySQLconnection();

	    try (Connection conn = DBConnection.getCnn();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        pstmt.setString(1, email);
	        ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {
	            return rs.getInt("user_id");
	        }
	    }
	    return -1; 
	}

	

}
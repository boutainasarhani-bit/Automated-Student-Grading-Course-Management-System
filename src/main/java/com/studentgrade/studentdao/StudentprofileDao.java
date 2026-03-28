
package com.studentgrade.studentdao;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import com.studentgrade.bean.User;
import com.studentgrade.connection.MySQLconnection;




public class StudentprofileDao {

	public User getUserProfile(int userId) {

		String sql = "SELECT user_id, full_name, email, phone_number, gender, department, profile_image, role "
				+ "FROM user WHERE user_id = ?";

		try (Connection conn = new MySQLconnection().getCnn(); PreparedStatement pstmt = conn.prepareStatement(sql)) {


			pstmt.setInt(1, userId);
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {


				User user = new User();
				user.setUserId(rs.getInt("user_id"));
				user.setFullName(rs.getString("full_name"));
				user.setEmail(rs.getString("email"));
				user.setPhoneNumber(rs.getString("phone_number"));
				user.setGender(rs.getString("gender"));
				user.setDepartment(rs.getString("department"));
				user.setProfileImage(rs.getString("profile_image"));
				user.setRole(rs.getString("role"));
				return user;

			}

		} catch (SQLException e) {


			e.printStackTrace();

		}

		return null;

	}



	public boolean updateUserProfile(int userId, String fullName, String email, String phoneNumber) {

		String sql = """
				    UPDATE user
				    SET full_name = ?, email = ?, phone_number = ?
				    WHERE user_id = ?
				""";
		MySQLconnection DBconnection = new MySQLconnection();

		try (Connection con = DBconnection.getCnn(); PreparedStatement ps = con.prepareStatement(sql)) {


			ps.setString(1, fullName);
			ps.setString(2, email);
			ps.setString(3, phoneNumber);
			ps.setInt(4, userId);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {


			e.printStackTrace();

		}

		return false;

	}



	public boolean checkCurrentPassword(int userId, String plainPassword) {

		String sql = "SELECT password FROM user WHERE user_id = ?";

		try (Connection con = new MySQLconnection().getCnn(); PreparedStatement ps = con.prepareStatement(sql)) {


			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {


				return BCrypt.checkpw(plainPassword, rs.getString("password"));

			}

		} catch (Exception e) {


			e.printStackTrace();

		}

		return false;

	}



	public boolean updatePassword(int userId, String newPassword) {

		String sql = "UPDATE user SET password = ? WHERE user_id = ?";

		try (Connection con = new MySQLconnection().getCnn(); PreparedStatement ps = con.prepareStatement(sql)) {


			String hashed = BCrypt.hashpw(newPassword, BCrypt.gensalt());

			ps.setString(1, hashed);
			ps.setInt(2, userId);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {


			e.printStackTrace();

		}

		return false;

	}



	public boolean setProfileImage(int userId, String fileName) {

		String sql = "UPDATE  user SET profile_image=? WHERE user_id=?";
		MySQLconnection DBconnection = new MySQLconnection();

		try (Connection con = DBconnection.getCnn(); PreparedStatement ps = con.prepareStatement(sql)) {


			ps.setString(1, fileName);
			ps.setInt(2, userId);

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {


			e.printStackTrace();
			return false;

		}

	}
	
	
	
	 public User getUserById(int userId) {
	        String sql = "SELECT user_id, full_name, email, phone_number, role, department,  create_at , profile_image "
	                   + "FROM user WHERE user_id = ?";
	        MySQLconnection DBconnection = new MySQLconnection();
	        try (Connection con = DBconnection.getCnn();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, userId);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                User user = new User();
	                user.setUserId(rs.getInt("user_id"));
	                user.setFullName(rs.getString("full_name"));
	                user.setEmail(rs.getString("email"));
	                user.setPhoneNumber(rs.getString("phone_number"));
	                user.setRole(rs.getString("role"));
	                user.setDepartment(rs.getString("department"));
	                user.setCreate_at(rs.getTimestamp("create_at"));
	                user.setProfileImage(rs.getString("profile_image"));

	                return user;
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return null; 
	    }



}

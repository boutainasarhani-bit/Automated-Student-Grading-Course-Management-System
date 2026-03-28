

package com.studentgrade.dao;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.TaskBean;
import com.studentgrade.bean.TaskOverviewBean;
import com.studentgrade.connection.MySQLconnection;




public class TaskDao {

	public boolean addTask(TaskBean task) {

		String sql = "INSERT INTO course_tasks (course_id, teacher_id, task_title, task_description, deadline, task_type, file_path) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
		MySQLconnection DBConnection = new MySQLconnection();

		try (Connection conn = DBConnection.getCnn(); PreparedStatement ps = conn.prepareStatement(sql)) {


			ps.setInt(1, task.getCourseId());
			ps.setInt(2, task.getTeacherId());
			ps.setString(3, task.getTaskTitle());
			ps.setString(4, task.getTaskDescription());
			ps.setTimestamp(5, new java.sql.Timestamp(task.getDeadline().getTime()));
			ps.setString(6, task.getTaskType());
			ps.setString(7, task.getFilePath());

			int rowsInserted = ps.executeUpdate();
			return rowsInserted > 0;

		} catch (SQLException e) {


			e.printStackTrace();
			return false;

		}

	}

	
	
	public List<TaskOverviewBean> getTaskOverviewByCourse(int courseId, int teacherId) {

	    List<TaskOverviewBean> list = new ArrayList<>();

	    String sql = """
	        SELECT
	            task_id,
	            task_title,
	            task_type,
	            deadline,
	            updated_at,
	            total_students,
	            completed_students
	        FROM course_tasks_overview_view
	        WHERE course_id = ? AND teacher_id = ?
	        ORDER BY updated_at DESC
	    """;

	    try (Connection conn = new MySQLconnection().getCnn();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, courseId);
	        ps.setInt(2, teacherId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            TaskOverviewBean task = new TaskOverviewBean();

	            task.setTaskId(rs.getInt("task_id"));
	            task.setTaskTitle(rs.getString("task_title"));
	            task.setTaskType(rs.getString("task_type"));
	            task.setDeadline(rs.getTimestamp("deadline"));
	            task.setUpdatedAt(rs.getTimestamp("updated_at"));
	            task.setTotalStudents(rs.getInt("total_students"));
	            task.setCompletedStudents(rs.getInt("completed_students"));

	            System.out.println("DEBUG: DAO fetched task: " + task.getTaskTitle() + " | Completed: "
	                    + task.getCompletedStudents() + "/" + task.getTotalStudents());
	            list.add(task);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}




}

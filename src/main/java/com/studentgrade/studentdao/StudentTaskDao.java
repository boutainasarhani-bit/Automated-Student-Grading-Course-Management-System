package com.studentgrade.studentdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.TaskOverviewBean;
import com.studentgrade.bean.TeacherTaskViewBean;
import com.studentgrade.connection.MySQLconnection;

public class StudentTaskDao {
	public List<TaskOverviewBean> getTasksForStudent(int courseId, int studentId) {
	    List<TaskOverviewBean> list = new ArrayList<>();

	    String sql = """
	        SELECT
	            task_id,
	            task_title,
	            task_type,
	            deadline,
	            updated_at,
	            file_path
	        FROM course_tasks
	        WHERE course_id = ?
	        ORDER BY updated_at DESC
	    """;

	    try (Connection conn = new MySQLconnection().getCnn();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, courseId); 

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            TaskOverviewBean task = new TaskOverviewBean();
	            task.setTaskId(rs.getInt("task_id"));
	            task.setTaskTitle(rs.getString("task_title"));
	            task.setTaskType(rs.getString("task_type"));
	            task.setDeadline(rs.getTimestamp("deadline"));
	            task.setUpdatedAt(rs.getTimestamp("updated_at"));
	            list.add(task);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	
	public TeacherTaskViewBean getStudentTask(int taskId, int studentId) {
        TeacherTaskViewBean bean = null;

        String sql = """
            SELECT 
                t.task_id, t.course_id, t.teacher_id, t.task_title, t.task_type,
                t.task_description, t.file_path AS taskfile_path, t.deadline, t.updated_at AS task_updated_at,
                c.course_name, c.course_code, c.department,
                e.enrollment_date, e.status AS enrollment_status,
                ts.status_id, ts.completion_status, ts.marks_obtained, ts.feedback, ts.marked_at,
                s.submission_id, s.submission_text, s.submission_files, s.submitted_at, s.is_latest
            FROM course_tasks t
            JOIN course c ON t.course_id = c.course_id
            JOIN course_enrollment e ON e.course_id = c.course_id AND e.student_id = ?
            LEFT JOIN student_task_status ts ON ts.task_id = t.task_id AND ts.student_id = ?
            LEFT JOIN student_task_submission s ON s.status_id = ts.status_id AND s.is_latest = 1
            WHERE t.task_id = ?
        """;

        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, studentId);
            ps.setInt(3, taskId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                bean = new TeacherTaskViewBean();

                bean.setTaskId(rs.getInt("task_id"));
                bean.setCourseId(rs.getInt("course_id"));
                bean.setTeacherId(rs.getInt("teacher_id"));
                bean.setTaskTitle(rs.getString("task_title"));
                bean.setTaskType(rs.getString("task_type"));
                bean.setTask_description(rs.getString("task_description"));
                bean.setTaskfile_path(rs.getString("taskfile_path"));
                bean.setDeadline(rs.getTimestamp("deadline"));
                bean.setTaskUpdatedAt(rs.getTimestamp("task_updated_at"));

                bean.setCourse_name(rs.getString("course_name"));
                bean.setCourse_code(rs.getString("course_code"));
                bean.setDepartment(rs.getString("department"));

                bean.setEnrollmentDate(rs.getTimestamp("enrollment_date"));
                bean.setEnrollmentStatus(rs.getString("enrollment_status"));

                bean.setStatusId(rs.getInt("status_id"));
                bean.setCompletionStatus(rs.getString("completion_status"));
                bean.setMarksObtained(rs.getBigDecimal("marks_obtained"));
                bean.setFeedback(rs.getString("feedback"));
                bean.setMarkedAt(rs.getTimestamp("marked_at"));

                bean.setSubmissionId(rs.getInt("submission_id"));
                bean.setSubmissionText(rs.getString("submission_text"));
                bean.setSubmissionFiles(rs.getString("submission_files"));
                bean.setSubmittedAt(rs.getTimestamp("submitted_at"));
                bean.setLatest(rs.getBoolean("is_latest"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    // Create a task_status row if it doesn't exist
    public int createTaskStatus(int taskId, int studentId, int teacherId) {
        String sql = """
            INSERT INTO student_task_status (task_id, student_id, teacher_id, completion_status)
            VALUES (?, ?, ?, 'pending')
        """;

        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, taskId);
            ps.setInt(2, studentId);
            ps.setInt(3, teacherId);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Mark previous submissions as not latest
    public void markOldSubmissionsNotLatest(int statusId) {
        String sql = "UPDATE student_task_submission SET is_latest = 0 WHERE status_id = ?";

        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, statusId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Submit a new task
    public boolean submitTask(int statusId, String submissionText, String submissionFiles) {
        // submissionFiles: comma-separated filenames
        String sql = "INSERT INTO student_task_submission (status_id, submission_text, submission_files, is_latest) VALUES (?, ?, ?, 1)";

        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, statusId);
            ps.setString(2, submissionText);
            ps.setString(3, submissionFiles);  

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // Update completion status
    public void updateCompletionStatus(int statusId, String status) {
        String sql = "UPDATE student_task_status SET completion_status = ? WHERE status_id = ?";

        try (Connection conn = new MySQLconnection().getCnn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, statusId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

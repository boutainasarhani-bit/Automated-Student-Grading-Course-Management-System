package com.studentgrade.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.TeacherTaskViewBean;
import com.studentgrade.connection.MySQLconnection;

public class TeacherTaskDao {


  

    /**
     * Get all students for a specific task for a teacher
     */
    public List<TeacherTaskViewBean> getStudentsForTask(int teacherId, int taskId) throws SQLException {
        List<TeacherTaskViewBean> students = new ArrayList<>();
        String sql =
        	    "SELECT v.*, u.profile_image " +
        	    "FROM teacher_task_view v " +
        	    "JOIN user u ON u.user_id = v.student_id " +
        	    "WHERE v.teacher_id = ? AND v.task_id = ? " +
        	    "ORDER BY v.student_name";
        
        
        MySQLconnection DBconnection = new MySQLconnection();

        try (Connection conn = DBconnection.getCnn();
        		
        		
        		PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            ps.setInt(2, taskId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TeacherTaskViewBean bean = new TeacherTaskViewBean();
                    bean.setTaskId(rs.getInt("task_id"));
                    bean.setCourseId(rs.getInt("course_id"));
                    bean.setTaskTitle(rs.getString("task_title"));
                    bean.setTaskType(rs.getString("task_type"));
                    bean.setDeadline(rs.getTimestamp("deadline"));
                    bean.setTaskUpdatedAt(rs.getTimestamp("task_updated_at"));

                    bean.setStudentId(rs.getInt("student_id"));
                    bean.setStudentName(rs.getString("student_name"));
                    bean.setStudentEmail(rs.getString("student_email"));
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
                    bean.setLatest((rs.getBoolean("is_latest")));
                    bean.setCourse_name(rs.getString("course_name"));
                    bean.setCourse_code(rs.getString("course_code"));
                    bean.setDepartment(rs.getString("department"));
                    bean.setTask_description(rs.getString("task_description"));
                    bean.setTaskfile_path(rs.getString("task_file"));
                    bean.setProfileImage(rs.getString("profile_image"));


                    students.add(bean);
                }
            }
        }

        return students;
    }

    /**
     * Update marks and feedback for a student
     */
    public boolean updateStudentMarks(int statusId, String completionStatus, 
                                      java.math.BigDecimal marks, String feedback) throws SQLException {
        String sql = "UPDATE student_task_status " +
                     "SET completion_status = ?, marks_obtained = ?, feedback = ?, marked_at = NOW() " +
                     "WHERE status_id = ?";
        MySQLconnection DBconnection = new MySQLconnection();

        try (Connection conn = DBconnection.getCnn();
        		
        		
        		PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, completionStatus);
            if (marks != null) {
                ps.setBigDecimal(2, marks);
            } else {
                ps.setNull(2, java.sql.Types.DECIMAL);
            }
            ps.setString(3, feedback);
            ps.setInt(4, statusId);

            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }

}

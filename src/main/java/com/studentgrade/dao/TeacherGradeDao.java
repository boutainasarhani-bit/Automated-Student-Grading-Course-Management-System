package com.studentgrade.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.Course;
import com.studentgrade.bean.StudentCourseGrade;
import com.studentgrade.connection.MySQLconnection;

public class TeacherGradeDao {

    /**
     * Get grades for ONE course taught by this teacher
     */
    public List<StudentCourseGrade> getGradesByCourse(int courseId, int teacherId) {
        List<StudentCourseGrade> list = new ArrayList<>();
        String sql = """
            SELECT v.student_id,
                   v.student_name,
                   v.student_email,
                   v.course_id,
                   v.course_name,
                   v.course_code,
                   v.total_obtained,
                   v.total_possible,
                   v.percentage,
                   v.grade
            FROM student_course_grade_view v
            JOIN course c ON v.course_id = c.course_id
            WHERE v.course_id = ?
              AND c.teacher_id = ?
            ORDER BY v.student_name
        """;

        try (Connection con = new MySQLconnection().getCnn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ps.setInt(2, teacherId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                StudentCourseGrade g = new StudentCourseGrade();
                g.setStudentId(rs.getInt("student_id"));
                g.setStudentName(rs.getString("student_name"));
                g.setStudentEmail(rs.getString("student_email"));
                g.setCourseId(rs.getInt("course_id"));
                g.setCourseName(rs.getString("course_name"));
                g.setCourseCode(rs.getString("course_code"));
                g.setTotalObtained(rs.getBigDecimal("total_obtained"));
                g.setTotalPossible(rs.getBigDecimal("total_possible"));
                g.setPercentage(rs.getBigDecimal("percentage"));
                g.setGrade(rs.getString("grade"));
                list.add(g);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Get grades for ALL courses taught by this teacher
     */
    public List<StudentCourseGrade> getAllGradesForTeacher(int teacherId) {
        List<StudentCourseGrade> list = new ArrayList<>();
        String sql = """
            SELECT v.student_id,
                   v.student_name,
                   v.student_email,
                   v.course_id,
                   v.course_name,
                   v.course_code,
                   v.total_obtained,
                   v.total_possible,
                   v.percentage,
                   v.grade
            FROM student_course_grade_view v
            JOIN course c ON v.course_id = c.course_id
            WHERE c.teacher_id = ?
            ORDER BY v.course_name, v.student_name
        """;

        try (Connection con = new MySQLconnection().getCnn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, teacherId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                StudentCourseGrade g = new StudentCourseGrade();
                g.setStudentId(rs.getInt("student_id"));
                g.setStudentName(rs.getString("student_name"));
                g.setStudentEmail(rs.getString("student_email"));
                g.setCourseId(rs.getInt("course_id"));
                g.setCourseName(rs.getString("course_name"));
                g.setCourseCode(rs.getString("course_code"));
                g.setTotalObtained(rs.getBigDecimal("total_obtained"));
                g.setTotalPossible(rs.getBigDecimal("total_possible"));
                g.setPercentage(rs.getBigDecimal("percentage"));
                g.setGrade(rs.getString("grade"));
                list.add(g);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    
    
    public List<Course> getCoursesByTeacher(int teacherId) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT course_id, course_name, course_code FROM course WHERE teacher_id = ? ORDER BY course_name";

        try (Connection con = new MySQLconnection().getCnn();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setCourseName(rs.getString("course_name"));
                c.setCourseCode(rs.getString("course_code"));
                courses.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return courses;
    }

}

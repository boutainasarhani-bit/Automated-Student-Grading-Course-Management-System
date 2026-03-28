package com.studentgrade.studentdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studentgrade.bean.StudentCourseGrade;
import com.studentgrade.connection.MySQLconnection;

public class StudentGradeDao {

    public List<StudentCourseGrade> getGradesByStudent(int studentId, Integer courseId) {
        List<StudentCourseGrade> grades = new ArrayList<>();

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
            WHERE v.student_id = ?
        """;

        if (courseId != null) {
            sql += " AND v.course_id = ?";
        }

        sql += " ORDER BY v.course_name";

        try (Connection con = new MySQLconnection().getCnn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            if (courseId != null) {
                ps.setInt(2, courseId);
            }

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
                grades.add(g);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return grades;
    }
}

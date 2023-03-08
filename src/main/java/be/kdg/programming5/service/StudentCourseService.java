package be.kdg.programming5.service;

import be.kdg.programming5.domain.Student;

import java.util.Set;

public interface StudentCourseService {
    void disEnrolledStudentsFromCourse(Long studentId, String courseName);
    void enrollStudentInCourse(Long studentId, String courseName);
    Set<Student> getEnrolledStudentsPerCourse(Long courseId);
}

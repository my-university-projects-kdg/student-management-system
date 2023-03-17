package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;

import java.util.Set;

public interface StudentCourseService {
    Boolean existCourse(Long courseId);

    Boolean existStudent(Long studentId);

    void removeStudentFromCourse(Course course, Student student);

    void addStudentToCourse(Long courseId, Long studentId);
}

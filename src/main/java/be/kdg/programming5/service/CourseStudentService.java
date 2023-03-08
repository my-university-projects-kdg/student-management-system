package be.kdg.programming5.service;

import org.springframework.stereotype.Service;

public interface CourseStudentService {

    void removeStudentFromCourse(Long courseId, Long studentId);
    void addStudentToCourse(Long courseId, Long studentId);
}

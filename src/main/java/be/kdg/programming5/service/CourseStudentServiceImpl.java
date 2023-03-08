package be.kdg.programming5.service;

import be.kdg.programming5.repository.CourseStudentRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseStudentServiceImpl implements CourseStudentService {
    private final CourseStudentRepository courseStudentRepository;

    public CourseStudentServiceImpl(CourseStudentRepository courseStudentRepository) {
        this.courseStudentRepository = courseStudentRepository;
    }

    @Override
    public void removeStudentFromCourse(Long courseId, Long studentId) {
        courseStudentRepository.removeStudentFromCourse(courseId, studentId);
    }


    public void addStudentToCourse(Long courseId, Long studentId) {
        courseStudentRepository.addStudentToCourse(courseId, studentId);

    }
}

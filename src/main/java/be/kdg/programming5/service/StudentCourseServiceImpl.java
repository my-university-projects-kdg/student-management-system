package be.kdg.programming5.service;


import be.kdg.programming5.repository.CourseRepository;
import be.kdg.programming5.repository.StudentCourseRepository;
import be.kdg.programming5.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Objects;

@Slf4j
@Service
@Profile("spring-data")
public class StudentCourseServiceImpl implements StudentCourseService {

    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;
    private final CourseRepository courseRepository;

    /**
     * Constructs a new StudentCourseServiceImpl instance with the specified repositories.
     *
     * @param studentRepository       the StudentRepository instance to use
     * @param studentCourseRepository the studentCourseRepository instance to use
     * @param courseRepository        the CourseRepository instance to use
     */
    public StudentCourseServiceImpl(StudentRepository studentRepository, StudentCourseRepository studentCourseRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.studentCourseRepository = studentCourseRepository;
        this.courseRepository = courseRepository;
    }

    /**
     * Checks whether a course with the specified ID exists.
     *
     * @param courseId the ID of the course to check
     * @return true if the course exists and false if otherwise
     */

    @Override
    public Boolean   existCourse(Long courseId) {
        return courseRepository.existsCourseById(courseId);
    }

    /**
     * Checks whether a student with the specified ID exists.
     *
     * @param studentId the ID of the student to check
     * @return true if the student exists and false if otherwise
     */
    @Override
    public Boolean existStudent(Long studentId) {
        return studentRepository.existsStudentById(studentId);
    }

    /**
     * Removes student from a specific course.
     *
     * @param courseId  the courseId to remove the student from
     * @param studentId the studentId to remove from the course
     */


    @Override
    @Transactional
    public void removeStudentFromCourse(Long courseId, Long studentId) {
        studentCourseRepository.removeStudentFromCourse(studentId, courseId);

    }

    /**
     * Adds the student to a specific course using the ids.
     *
     * @param courseId  the ID of the course to add the student to
     * @param studentId the ID of the student to add to the course
     */
    @Override
    @Transactional
    public void addStudentToCourse(Long courseId, Long studentId) {
        studentCourseRepository.addStudentToCourse(studentId, courseId);
    }

    @Override
    public boolean existsStudentAndCourse(Long studentId, Long courseId) {
        return existStudent(studentId) && existCourse(courseId);
    }
}

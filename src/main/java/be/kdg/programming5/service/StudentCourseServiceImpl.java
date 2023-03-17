package be.kdg.programming5.service;


import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.repository.CourseRepository;
import be.kdg.programming5.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Profile("spring-data")
public class StudentCourseServiceImpl implements StudentCourseService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    /**
     * Constructs a new StudentCourseServiceImpl instance with the specified repositories.
     *
     * @param studentRepository the StudentRepository instance to use
     * @param courseRepository  the CourseRepository instance to use
     */
    public StudentCourseServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    /**
     * Checks whether a course with the specified ID exists.
     *
     * @param courseId the ID of the course to check
     * @return true if the course exists and false if otherwise
     */

    @Override
    public Boolean existCourse(Long courseId) {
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
     * @param course  the course to remove the student from
     * @param student the student to remove from the course
     */
    @Override
    public void removeStudentFromCourse(Course course, Student student) {
        courseRepository.removeStudentFromCourse(course.getId(), student.getId());
    }

    /**
     * Adds the student to a specific course using the ids.
     *
     * @param courseId  the ID of the course to add the student to
     * @param studentId the ID of the student to add to the course
     */
    @Override
    public void addStudentToCourse(Long courseId, Long studentId) {
        courseRepository.enrolledStudentsToCourse(courseId, studentId);

    }

}

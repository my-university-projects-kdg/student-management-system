package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.repository.CourseRepository;
import be.kdg.programming5.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import javax.persistence.EntityNotFoundException;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
@Profile("springdata")
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    @Autowired
    public CourseServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Course> getAllCourses() {
        return (List<Course>) courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long courseId) {
        return courseRepository.findCourseByIdAndStudents(courseId);
    }

    @Override
    public Course getCourseByName(String courseName) {
        return courseRepository.findCourseByName(courseName);
    }


    @Override
    public Course addCourse(String name, String description) {
        Course course = new Course(name, description);
        courseRepository.save(course);
        return course;
    }

    @Override
    public Set<Student> getEnrolledStudentsPerCourse(Long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new NotFoundException(String.format("Course with %d not found", courseId)));
        return Objects.requireNonNull(course).getStudents();
    }

    @Override
    public List<Course> searchCourseByNameOrDescription(String value) {
        return courseRepository.findCourseByNameOrDescription(value);
    }

    @Override
    public void deleteCourseById(Long courseId) {
        courseRepository.deleteCourseWithoutStudents(courseId);
        courseRepository.deleteCourseById(courseId);
    }

    @Override
    public void updateCourse(Long id, String name, String description, LocalDate registrationDate) {
        courseRepository.updateCourse(id, name, description, registrationDate);

    }


}
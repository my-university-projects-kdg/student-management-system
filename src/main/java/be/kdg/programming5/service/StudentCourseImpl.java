package be.kdg.programming5.service;


import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.repository.StudentRepository;
import be.kdg.programming5.service.CourseService;
import be.kdg.programming5.service.StudentCourseService;
import be.kdg.programming5.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Set;

@Slf4j
@Service
@Profile("springdata")
public class StudentCourseImpl implements StudentCourseService {

    private final StudentService studentService;
    private final StudentRepository studentRepository;
    private final CourseService courseService;

    public StudentCourseImpl(StudentService studentService, StudentRepository studentRepository, CourseService courseService) {
        this.studentService = studentService;
        this.studentRepository = studentRepository;
        this.courseService = courseService;
    }


    @Override
    public void disEnrolledStudentsFromCourse(Long studentId, String courseName) {
        Course course = courseService.getCourseByName(courseName);
        Student student = studentRepository.findById(studentId).orElse(null);
        if (student != null) {
            course.getStudents().removeIf(s -> Objects.equals(student, s));
            student.getCourses().removeIf(c -> Objects.equals(c.getId(), course.getId()));

            studentRepository.update(student.getId(), student.getFirstName(), student.getLastName(),
                    student.getGender(), student.getBirthdate(), student.getEmail());
        }
    }

    @Override
    public void enrollStudentInCourse(Long studentId, String courseName) {
        Student student = studentService.getStudentById(studentId);
        if (student != null) {
            student.getCourses().add(courseService.getCourseByName(courseName));
            studentRepository.save(student);
        }
    }

    @Override
    public Set<Student> getEnrolledStudentsPerCourse(Long courseId) {
        Course course = courseService.getCourseById(courseId);
        return Objects.requireNonNull(course).getStudents();
    }

}

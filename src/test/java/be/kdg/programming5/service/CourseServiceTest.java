package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.exception.CourseAlreadyExistsException;
import be.kdg.programming5.repository.CourseRepository;
import be.kdg.programming5.repository.StudentRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseServiceTest {
    @Autowired
    private CourseService sut;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentRepository studentRepository;

    @BeforeAll
    void setup() {
        var course = new Course("TestingCourseForService", "Testing course for beginners");
        var student = new Student("Celestina", "Grace", null, "celete@gmail.com");

        student.addCourse(course);
        course.addStudent(student);

        courseRepository.save(course);
        studentRepository.save(student);
    }

    @Test
    void addCourseShouldAddANewCourseToTheDatabaseIfTheCourseNameDoesNotExists() {
        // Arrange - given
        var courseName = "NewCourseName";
        var courseDescription = "Enroll now for 30% discount";

        // Act - when
        sut.addCourse(courseName, courseDescription);

        // Assert - then
        var retrieveNewCourse = sut.getCourseByName(courseName);

        assertNotNull(retrieveNewCourse);
        assertThat(retrieveNewCourse.getDescription()).isEqualTo(courseDescription);
    }

    @Test
    void addCourseShouldNotAddANewCourseToTheDatabaseIfTheCourseNameExists() {
        // Arrange - given
        var courseName = "TestingCourseForService";
        var courseDescription = "Enroll now for 30% discount";

        // Act - when and assert
        assertThatThrownBy(() -> sut.addCourse(courseName, courseDescription))
                .isInstanceOf(CourseAlreadyExistsException.class);

        // Assert - then
        var retrieveNewCourse = sut.getCourseByName(courseName);

        assertNotNull(retrieveNewCourse);
        assertNotEquals(retrieveNewCourse.getDescription(), courseDescription);
        assertEquals(retrieveNewCourse.getDescription(), "Testing course for beginners");

    }

    @Test
    public void deleteCourseByIdShouldNotDeleteItsStudentIfTheCourseExists() {
        // Arrange - given
        var course = sut.getCourseById(1L);
        var numberOfCoursesBefore = sut.getAllCourses().size();
        var numberOfEnrolledStudentsBefore = studentService.getAllStudents().size();

        // Act - when
        sut.deleteCourseById(course.getId());

        // Assert - then
        var numberOfCoursesAfter = sut.getAllCourses().size();
        var numberOfEnrolledStudentsAfter = studentService.getAllStudents().size();

        assertNotNull(course);
        assertThat(numberOfEnrolledStudentsBefore).isGreaterThanOrEqualTo(1);

        assertEquals(numberOfCoursesBefore - 1, numberOfCoursesAfter);
        assertEquals(numberOfEnrolledStudentsBefore, numberOfEnrolledStudentsAfter);
    }

    @Test
    public void deleteCourseByIdShouldNotDeleteAnyOtherCourseIfTheCourseNotExists() {
        // Arrange - given
        var course = sut.getCourseById(0L);
        var numberOfCoursesBefore = sut.getAllCourses().size();
        var numberOfEnrolledStudentsBefore = studentService.getAllStudents().size();

        // Act - when
        assertThatThrownBy(() -> sut.deleteCourseById(course.getId()))
                .isInstanceOf(NullPointerException.class);

        // Assert - then
        var numberOfCoursesAfter = sut.getAllCourses().size();
        var numberOfEnrolledStudentsAfter = studentService.getAllStudents().size();

        assertNull(course);
        assertThat(numberOfEnrolledStudentsBefore).isGreaterThanOrEqualTo(1);
        assertThat(numberOfCoursesBefore).isGreaterThanOrEqualTo(1);
        assertEquals(numberOfCoursesBefore, numberOfCoursesAfter);
        assertEquals(numberOfEnrolledStudentsBefore, numberOfEnrolledStudentsAfter);
    }
}
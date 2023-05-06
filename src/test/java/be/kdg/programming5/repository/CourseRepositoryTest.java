package be.kdg.programming5.repository;


import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Objects;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseRepositoryTest {
    @Autowired
    private CourseRepository sut;
    @Autowired
    private StudentRepository studentRepository;

    @BeforeAll
    void setup() {
        var course1 = new Course("TestingCourse1", "Testing course for beginners");
        var course2 = new Course("Catering", "Food is the new found love");
        var course3 = new Course("Bash Script", "Linux for Beginners");

        var student = new Student("Celestina", "Wayne", null, "cele@gmail.com");

        student.addCourse(course1);
        course1.addStudent(student);

        sut.saveAll(List.of(course1, course2, course3));
        studentRepository.save(student);

    }

    @Test
    void findCourseByNameOrDescriptionShouldReturnACourseWithAGivenCourseNameOrPartOfACourseName() {
        // Arrange - given
        var searchValue = "Catering";

        // Act - when
        var returnedCourses = sut.findCourseByNameOrDescription(searchValue);

        // Assert - then
        assertThat(returnedCourses.size()).isEqualTo(1);
        assertThat(returnedCourses.get(0).getDescription()).isEqualTo("Food is the new found love");


    }

    @Test
    void findCourseByNameOrDescriptionShouldReturnListOfCoursesWithAGivenCourseDescriptionOrPartOfACourseDescription() {
        // Arrange - given
        var searchValue = "Beginners";

        // Act - when
        var returnedCourses = sut.findCourseByNameOrDescription(searchValue);

        // Assert - then
        assertThat(returnedCourses.size()).isGreaterThan(1);
        assertTrue(returnedCourses.stream().anyMatch(course -> Objects.equals(course.getDescription(), "Linux for Beginners")));


    }

    @Test
    void removeStudentsFromCourseShouldReturnNullIfTheCourseDoesNotExists() {
        // Arrange - given
        var course = sut.findCourseByName("FakeCourseForTestingPurpose");

        // Act - when
        assertThatThrownBy(() -> sut.removeStudentsFromCourse(course.getId()))
                    .isInstanceOf( NullPointerException.class);

        // Assert - then
        assertNull(course);
    }


//    @Test
//    void removeStudentsFromCourseShouldRemoveAllStudentsFromACourseIfTheCourseExists() {
//        //TODO error with transaction with needs to fixed
//
//        // Arrange - given
//        var course = sut.findCourseByName("TestingCourse1");
//        var numberOfStudentEnrolledBefore = course.getStudents().size();
//
//        // Act - when
//        sut.removeStudentsFromCourse(course.getId());
//
//        // Assert - then
//        assertNotNull(course);
//        assertNotNull(course.getStudents());
//        assertThat(numberOfStudentEnrolledBefore).isGreaterThanOrEqualTo(1);
//
//        var updatedCourse = sut.findCourseByName("TestingCourse1");
//
//        assertNotNull(updatedCourse);
//        assertNull(updatedCourse.getStudents());
//
//    }
}
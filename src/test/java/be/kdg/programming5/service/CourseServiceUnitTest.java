package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.exception.CourseAlreadyExistsException;
import be.kdg.programming5.repository.CourseRepository;
import org.assertj.core.api.AbstractThrowableAssert;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataIntegrityViolationException;


import java.time.LocalDate;
import java.util.HashSet;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.testng.Assert.*;
import static org.testng.AssertJUnit.assertNotNull;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseServiceUnitTest {
    @Autowired
    private CourseService sut;

    @MockBean
    private CourseRepository courseRepository;
    private Course course;

    @BeforeEach
    void setup() {

        course = new Course(
                123412L,
                LocalDate.now(),
                "Programming 5",
                "This is only for testing purposes",
                new HashSet<>());
    }

    @Test
    void getCourseByNameShouldReturnACourseWithTheGivenNameIfTheNameExistsInTheDatabase() {
        // Arrange - given
        var courseName = "Programming 5";

        given(courseRepository.findCourseByName(courseName)).willReturn(course);

        // Act - when
        var returnedCourse = sut.getCourseByName(courseName);

        // Assert - then
        verify(courseRepository, times(1)).findCourseByName(courseName);
        assertNotNull(returnedCourse);
        assertEquals(returnedCourse.getId(), 123412L);
        assertEquals(returnedCourse.getName(), "Programming 5");
        assertEquals(returnedCourse.getRegistrationDate(), LocalDate.now());
        assertEquals(returnedCourse.getStudents().size(), 0);
        assertEquals(returnedCourse.getDescription(), "This is only for testing purposes");

    }

    @Test
    void getCourseByNameShouldReturnANullIfTheGivenNameDoesNotExistsInTheDatabase() {
        // Arrange - given
        var courseName = "Programming 5";
        given(courseRepository.findCourseByName(anyString())).willReturn(null);

        // Act - when
        var returnedCourse = sut.getCourseByName(courseName);

        // Assert - then
        verify(courseRepository, times(1)).findCourseByName(courseName);
        assertNull(returnedCourse);

    }

    @Test
    void addCourseShouldSaveANewCourseObjectToTheDatabase() {
        // Arrange - given
        given(courseRepository.save(any())).willAnswer(invocation -> {
            course = invocation.getArgument(0);
            course.setId(123412L);
            return course;
        });

        var courseName = "Programming 5";
        var courseDescription = "This is only for testing purposes";

        // Act - when
        var createdCourse = sut.addCourse(courseName, courseDescription);

        // Assert - then
        verify(courseRepository, times(1)).save(any());
        verify(courseRepository).save(argThat(course -> {
            assertThat(course.getName()).isEqualTo(courseName);
            assertThat(course.getDescription()).isEqualTo(courseDescription);
            return true;
        }));
        assertThat(createdCourse).usingRecursiveComparison().isEqualTo(course);
    }


    @Test
    void addCourseShouldNotUpdateTheDatabaseIfTheCourseNameAlreadyExists() {
        // Arrange - given
        var courseName = "Programming 5";
        var courseDescription = "Advanced Java";
        given(courseRepository.findCourseByName(courseName)).willReturn(course);
        given(courseRepository.existsCourseByName(anyString())).willThrow(CourseAlreadyExistsException.class);

        // Act - when
        assertThatThrownBy(() -> sut.addCourse(courseName, courseDescription))
                .isInstanceOf(CourseAlreadyExistsException.class);


        //  Assert - then
        verify(courseRepository, times(0)).save(any());
        assertThat(course.getName()).isEqualTo(courseName);
        assertThat(course.getDescription()).isNotEqualToIgnoringCase(courseDescription);
    }

    @Test
    void addCourseShouldNotSaveANewCourseObjectToTheDatabaseIfTheCourseNameAlreadyExists() {
        // Arrange - given
        var courseName = "Programming 5";
        var courseDescription = "Advanced Java";
        given(courseRepository.existsCourseByName(anyString())).willThrow(CourseAlreadyExistsException.class);

        // Act - when
        assertThatThrownBy(() -> sut.addCourse(courseName, courseDescription))
                .isInstanceOf(CourseAlreadyExistsException.class);


        //  Assert - then
        verify(courseRepository, times(1)).existsCourseByName(courseName);
        verify(courseRepository, times(0)).save(any());
    }
}
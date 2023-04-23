package be.kdg.programming5.repository;


import be.kdg.programming5.domain.Course;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseRepositoryTest {
    @Autowired
    private CourseRepository sut;

    @BeforeEach
    void setup() {
        var course1 = new Course("TestingCourse1", "Testing course for beginners");
        var course2 = new Course("Catering", "Food is the new found love");
        sut.saveAll(List.of(course2, course1));

    }

    @Test
    void findCourseByNameOrDescriptionShouldReturnAListAllCoursesWithTheNameOrDescriptionGiven() {
        // Arrange - given
        var searchValue = "Catering";

        // Act - when
        var returnedCourses = sut.findCourseByNameOrDescription(searchValue);

        // Assert - then
        assertThat(returnedCourses.size()).isEqualTo(1);
        assertThat(returnedCourses.get(0).getDescription()).isEqualTo("Food is the new found love");



    }

}
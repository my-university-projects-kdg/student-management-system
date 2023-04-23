//package be.kdg.programming5.service;
//
//import be.kdg.programming5.domain.Course;
//import be.kdg.programming5.domain.Student;
//import be.kdg.programming5.repository.CourseRepository;
//import be.kdg.programming5.repository.StudentRepository;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.BDDMockito.given;
//
//import static org.mockito.Mockito.*;
//
//@SpringBootTest
//class CourseServiceUnitTest {
//    @Autowired
//    private CourseService courseService;
//    @MockBean
//    private CourseRepository courseRepository;
//    @MockBean
//    private StudentRepository studentRepository;
//    private List<Course> courses;
//    private List<Student> students;
//
//    @BeforeEach
//    void setup() {
//        var course1 = new Course("Artificial Intelligence Ethics", "Introduction to Bias/Fairness/Transparency/Accountability");
//        var course2 = new Course("Introduction to Programming", "Learn the basics of programming with this introductory course.");
//
//        var student1 = new Student("Bob", "Smith", null, "bob@gmail.com");
//        var student2 = new Student("Ashely", "Martens", null, "mart@gmail.com");
//
//        student1.getCourses().add(course1);
//        student2.getCourses().add(course1);
//
//        course1.addStudent(student1);
//        course1.addStudent(student2);
//        courses = new ArrayList<>(List.of(course1, course2));
//        students = new ArrayList<>(List.of(student1, student2));
//    }
//
//    @Test
//    void deleteCourseByIdShouldNotDeleteItsStudentsWithAValidId() {
//
//        // Arrange - given
//        Long courseId = 1L;
//        given(courseRepository.findAll()).willReturn(courses);
//        given(studentRepository.findAll()).willReturn(students);
//
//        var courseSize = courseService.getAllCourses().size();
//        int courseSizeBefore = courseService.getAllCourses().size();
//        int studentSizeBefore = studentRepository.findAll().size();
//
//        // Act - when
//
//        courseService.deleteCourseById(courseId);
//
//        // Assert - then
//        verify(courseRepository, times(1)).removeStudentsFromCourse(courseId);
//        verify(courseRepository, times(1)).deleteCourse(courseId);
//
//        verify(courseRepository, times(1)).removeStudentsFromCourse(courseId);
//        verify(courseRepository, times(1)).deleteCourse(courseId);
//
//        int courseSizeAfter = courseService.getAllCourses().size();
//        int studentSizeAfter = studentRepository.findAll().size();
//
//        assertThat(courseSizeAfter).isEqualTo(courseSizeBefore - 1);
//        assertThat(studentSizeAfter).isEqualTo(studentSizeBefore);
//        assertNull(courseService.getCourseById(courseId));
//
//    }
//}

//package be.kdg.programming5.service;
//
//import be.kdg.programming5.domain.Course;
//import be.kdg.programming5.domain.Student;
//import be.kdg.programming5.repository.CourseRepository;
//import be.kdg.programming5.repository.StudentRepository;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestInstance;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Profile;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc(addFilters = false)
//@TestInstance(TestInstance.Lifecycle.PER_CLASS)
//class StudentCourseServiceTest {
//    @Autowired
//    private CourseService courseService;
//    @Autowired
//    private CourseRepository courseRepository;
//    @Autowired
//    private StudentRepository studentRepository;
//    @Autowired
//    private StudentCourseService studentCourseService;
//
//
//    @BeforeAll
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
//
//        List<Course> courses = new ArrayList<>(List.of(course1, course2));
//        List<Student> students = new ArrayList<>(List.of(student1, student2));
//
//
//        courseRepository.saveAll(courses);
//        studentRepository.saveAll(students);
//    }
//
//    @Test
//    void removeStudentFromCourse() {
//
//        var numberOfStudentsEnrolledForCourseOne = courseService.getCourseById(1L).getStudents().size();
//        studentCourseService.removeStudentFromCourse(1L, 1L);
//        var numberOfStudentsEnrolledForCourseOneAfterDeletingStudentOne = courseService.getCourseById(1L).getStudents().size();
//
//        assertEquals(numberOfStudentsEnrolledForCourseOne - 1, numberOfStudentsEnrolledForCourseOneAfterDeletingStudentOne);
//    }
//
//}
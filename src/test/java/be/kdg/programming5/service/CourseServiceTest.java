//package be.kdg.programming5.service;
//
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestInstance;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//@TestInstance(TestInstance.Lifecycle.PER_CLASS)
//class CourseServiceTest {
//    @Autowired
//    private CourseService courseService;
//    @Autowired
//    private StudentService studentService;
//
//    @Test
//    public void deleteCourseByIdShouldNotDeleteItsStudent() {
//        //Arrange
//        var numberOfCourses = courseService.getAllCourses().size();
//        var numberOfEnrolledStudents = studentService.getAllStudents().size();
//
//        //Act
//        courseService.deleteCourseById(1L);
//
//        //Assert
//        assertEquals(numberOfCourses - 1, courseService.getAllCourses().size());
//        assertEquals(numberOfEnrolledStudents, studentService.getAllStudents().size());
//    }
//
//
//}
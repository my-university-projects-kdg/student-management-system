package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.CourseStudentDto;
import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.repository.CourseRepository;

import static org.hamcrest.Matchers.equalTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import be.kdg.programming5.repository.StudentRepository;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@AutoConfigureMockMvc(addFilters = false)
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CoursesControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private StudentRepository studentRepository;

    @BeforeAll
    void setup() {
        var course1 = new Course("Artificial Intelligence Ethics", "Introduction to Bias/Fairness/Transparency/Accountability");
        var course2 = new Course("Web Development 101", "Get started with web development and learn HTML, CSS, and JavaScript.");
        var course3 = new Course("Introduction to Programming", "Learn the basics of programming with this introductory course.");
        var course4 = new Course("Machine Learning with Python", "Learn how to build and train machine learning models using Python.");
        var course5 = new Course("General Science", "Learn advanced programming concepts");
        List<Course> courses = new ArrayList<>(List.of(course1, course2, course3, course4, course5));
        courseRepository.saveAll(courses);
    }


    @Test
    public void searchCoursesShouldSearchCoursesInsensitive() throws Exception {

        mockMvc.perform(get("/api/courses/search")
                        .queryParam("searchValue", "web")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
                .andExpect(jsonPath("$.length()", equalTo(1)));

    }

    @Test
    void searchCourses() throws Exception {
        var course6 = new Course("Programming 1", "Learn programming basics");
        var course7 = new Course("Java Fundamentals", "Learn the fundamentals of Java programming language.");
        // Arrange
        var student1 = new Student("Bob", "Smith", null, "bob@gmail.com");
        var student2 = new Student("Ashely", "Martens", null, "mart@gmail.com");

        student1.getCourses().add(course6);
        student1.getCourses().add(course7);

        course6.addStudent(student1);
        course7.addStudent(student1);

        List<Course> courses = new ArrayList<>(List.of(course6, course7));
        List<Student> students = new ArrayList<>(List.of(student1, student2));

        courseRepository.saveAll(courses);
        studentRepository.saveAll(students);

        mockMvc.perform(get("/api/courses/search")
                        .param("searchValue", "programming 1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
                .andExpect(jsonPath("$[0].id", equalTo(6)))
                .andExpect(jsonPath("$[0].name", equalTo("Programming 1")))
                .andExpect(jsonPath("$[0].description", equalTo("Learn programming basics")))
//                .andExpect(jsonPath("$[0].registrationDate", equalTo(LocalDate.now())))
                .andExpect(jsonPath("$[0].students[0].firstName", equalTo("Bob")))
                .andExpect(jsonPath("$[0].students[0].lastName", equalTo("Smith")));

    }

    @Test
@Transactional
    public void updateCourse() throws Exception {
        var course = new Course("Math", "Math for Beginners");
        courseRepository.save(course);
        courseRepository.updateCourse(course.getId(), "Mathematics", "Introduction to Mathematics");
        mockMvc.perform(patch("/api/courses")
                        .param("name", "Mathematics")
                        .param("description", "Introduction to Mathematics")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.name", equalTo("Mathematics")))
                .andExpect(jsonPath("$.description", equalTo("Introduction to Mathematics")));
    }


//    @Test
////    @Transactional
////    I can not get this to work
//    public void updateCourse() throws Exception {
//        // Create a new course with the initial name and description
//        Course course = new Course("Math", "Math for Beginners");
//        courseRepository.save(course);
//
//        // Update the course with new name and description
//        String newName = "Mathematics";
//        String newDescription = "Introduction to Mathematics";
////        courseRepository.updateCourse(course.getId(), newName, newDescription);
//
//        // Make a POST request to update the course
//        mockMvc.perform(post("/api/courses")
//                        .param("name", newName)
//                        .param("description", newDescription)
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
//                .andExpect(jsonPath("$.id", equalTo(course.getId())))
//                .andExpect(jsonPath("$.name", equalTo(newName)))
//                .andExpect(jsonPath("$.description", equalTo(newDescription)));
//    }

}
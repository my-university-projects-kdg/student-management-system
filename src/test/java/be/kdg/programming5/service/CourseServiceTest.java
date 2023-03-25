//package be.kdg.programming5.service;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.times;
//
//@SpringBootTest
//class CourseServiceTest {
//    void testAddCourse() throws Exception {
//        String name = "Test Course";
//        String description = "This is a test course";
//        Course course = new Course(name, description);
//
//        when(courseRepository.save(any(Course.class))).thenReturn(course);
//
//        mockMvc.perform(MockMvcRequestBuilders.post("/courses")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("{ \"name\": \"" + name + "\", \"description\": \"" + description + "\" }"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name", is(name)))
//                .andExpect(jsonPath("$.description", is(description)));
//
//        verify(courseRepository, times(1)).save(any(Course.class));
//    }
//
//    @Test
//     void testGetCourseById() throws Exception {
//        Long courseId = 1L;
//        var course = new Course(courseId, "Test Course", "This is a test course");
//
//        when(courseRepository.findCourseByIdAndStudents(courseId)).thenReturn(course);
//
//        mockMvc.perform(MockMvcRequestBuilders.get("/courses/" + courseId))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id", is(courseId.intValue())))
//                .andExpect(jsonPath("$.name", is(course.getName())))
//                .andExpect(jsonPath("$.description", is(course.getDescription())));
//
//        verify(courseRepository, times(1)).findCourseByIdAndStudents(courseId);
//    }
//
//}
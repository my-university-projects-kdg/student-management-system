package be.kdg.programming5.controllers.api;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.service.CourseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc()
@WithUserDetails("admin")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CoursesControllerUnitTest {

    @MockBean
    private CourseService courseService;
    @Autowired
    private MockMvc mockMvc;

    @Test
    public void deleteCourseByIdShouldReturnNotFoundForNonExistingCourse() throws Exception {
        // Arrange - given
        given(courseService.getCourseById(anyLong())).willReturn(null);

        // Act - when
        mockMvc.perform(delete("/api/courses/{courseId}", 1L)
                        .with(csrf()))
                // Assert - then
                .andExpect(status().isNotFound());
        verify(courseService, times(1)).getCourseById(anyLong());
        verify(courseService, times(0)).deleteCourseById(anyLong());
    }

    @Test
    public void deleteCourseByIdShouldReturnNoContentForExistingCourse() throws Exception {
        // Arrange - given
        var course = new Course("Delete Course", "Introduction to deleting course");
        given(courseService.getCourseById(anyLong())).willReturn(course);

        // Act - when
        mockMvc.perform(delete("/api/courses/{courseId}", 1L)
                        .with(csrf()))
                // Assert - then
                .andExpect(status().isNoContent());
        verify(courseService, times(1)).getCourseById(anyLong());
        verify(courseService, times(1)).deleteCourseById(anyLong());
    }
    @Test
    @WithMockUser(username = "bob_smith")
    public void deleteCourseByIdShouldFailedWithoutAdminRole() throws Exception {
        // Arrange - given
        var course = new Course("Delete Course", "Introduction to deleting course");
        given(courseService.getCourseById(anyLong())).willReturn(course);

        // Act - when
        mockMvc.perform(delete("/api/courses/{courseId}", 1L)
                        .with(csrf()))
                // Assert - then
                .andExpect(status().isForbidden());
        verify(courseService, times(0)).getCourseById(anyLong());
        verify(courseService, times(0)).deleteCourseById(anyLong());
    }
}



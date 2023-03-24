package be.kdg.programming5.controllers.api;//package be.kdg.programming5.controllers.api;

class CoursesControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CourseRepository courseRepository;

    @BeforeAll
    void setUP() {
        courseRepository.save(new Course("Artificial Intelligence Ethics", "Introduction to Bias/Fairness/Transparency/Accountability"));
        courseRepository.save(new Course("Web Development 101", "Get started with web development and learn HTML, CSS, and JavaScript."));
        courseRepository.save(new Course("Introduction to Programming", "Learn the basics of programming with this introductory course."));
        courseRepository.save(new Course("Machine Learning with Python", "Learn how to build and train machine learning models using Python."));
        courseRepository.save(new Course("Java Fundamentals", "Learn the fundamentals of Java programming language."));

    }


        @Test
        public void searchCoursesShouldSearchCoursesInsensitive () throws Exception {
            Act
            mockMvc.perform(get("/api/courses/search")
                    .queryParam("searchValue", "web")
                    .accept("Accept", MediaType.APPLICATION_JSON.toString()))

            Assert
                    .andExpect(status().isOk())
                    .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
                    .andExpect(jsonPath("$.length()", equalTo(4)));

        }

    }
}
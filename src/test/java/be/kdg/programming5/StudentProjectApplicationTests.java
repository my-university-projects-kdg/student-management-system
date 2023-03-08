package be.kdg.programming5;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.repository.jdbcTemplate.CourseRepositoryJdbcImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@SpringBootTest
class StudentProjectApplicationTests {

    @Autowired
    JdbcTemplate jdbcTemplate ;
    CourseRepository courseRepository = new CourseRepositoryJdbcImpl(new SimpleJdbcInsert(jdbcTemplate).getJdbcTemplate());
    @Test
    void contextLoads() {
        testForCourse();
    }

    void testForCourse() {
        jdbcTemplate.execute("DROP TABLE  IF EXISTS courses");
        jdbcTemplate.execute("CREATE TABLE courses(id bigint generated always as identity , name text, description text)");
        List<Course> courses = new ArrayList<>(
                List.of(new Course("Course A", "this is course A"),
                        new Course("Course B", "this is course B"),
                        new Course("Course C", "this is course C"),
                        new Course("Course D", "this is course D")));
        courses.forEach(courseRepository::save);
        System.out.println(courseRepository.findAll());

    }
}

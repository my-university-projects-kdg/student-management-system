package be.kdg.programming5.repository;


import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.util.LocalDateSerializer;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 07 07/10/2022
 */
@Component
public class JSonWriterRepositoryImpl implements JSonWriterRepository {
    private static final String STUDENT_JSON = "students.json";
    private static final String COURSES_JSON = "courses.json";

    private final Gson gson;

    @Autowired
    public JSonWriterRepositoryImpl() {
        GsonBuilder builder = new GsonBuilder();
        builder.excludeFieldsWithoutExposeAnnotation();

        builder.generateNonExecutableJson();
                builder.setPrettyPrinting();
        builder.registerTypeAdapter(LocalDate.class, new LocalDateSerializer());
        gson = builder.create();
    }

    @Override
    public void writeStudents(List<Student> students) {
//        String json = gson.toJson(students);
        try (FileWriter writer = new FileWriter(STUDENT_JSON)) {
            writer.write(gson.toJson(students));
        } catch (IOException e) {
            throw new RuntimeException("Unable to save students to JSON", e);
        }
    }

    @Override
    public void writeCourses(List<Course> courses) {
//        String json = gson.toJson(courses);
        try (FileWriter writer = new FileWriter(COURSES_JSON)) {
            writer.write(gson.toJson(courses));
        } catch (IOException e) {
            throw new RuntimeException("Unable to save courses to JSON", e);
        }
    }

//    public void readRestaurantsToFile(List<Restaurant> data) {
//        try (FileWriter writer = new FileWriter(RESTAURANT_FILE)) {
//            writer.write(gson.toJson(data));
//            System.out.println("Writing to file......");
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }
//    }
}

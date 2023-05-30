package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.repository.CourseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.Scanner;

@Service
@Slf4j
public class CourseCsvServiceImpl implements CourseCsvService {
    private final CourseRepository courseRepository;

    public CourseCsvServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Async
    @Override
    public void processCsv(InputStream csvStream) {
        try (Scanner scanner = new Scanner(csvStream)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(",");
                try {
                    var course = createCourseFromCsvValues(values);
                    Thread.sleep(1000);
                    courseRepository.save(course);
                } catch (InterruptedException e) {
                    log.error("Error processing course from CSV: {}", e.getMessage());
                }
            }
        } catch (Exception e) {
            log.error("Error reading CSV: {}", e.getMessage());
        }
    }

    private Course createCourseFromCsvValues(String[] values) throws InterruptedException {
        String description = values[1].trim();
        String name = values[2].trim();
        LocalDate registrationDate = LocalDate.parse(values[3].trim());
        return new Course(name, description, registrationDate);
    }
}

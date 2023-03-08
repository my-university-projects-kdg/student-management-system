package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.repository.JSonWriterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class JsonWriterServiceImpl implements JsonWriterService {
    private final JSonWriterRepository jSonWriterRepository;
    private final StudentService studentService ;

    @Autowired
    public JsonWriterServiceImpl(JSonWriterRepository jSonWriterRepository, StudentService studentService) {
        this.jSonWriterRepository = jSonWriterRepository;
        this.studentService = studentService;
    }

    @Override
    public void writeStudents(List<Student> students) {
        jSonWriterRepository.writeStudents(studentService.getAllStudents());

    }

    @Override
    public void writeCourses(List<Course> courses) {
        jSonWriterRepository.writeCourses(courses);
    }
}

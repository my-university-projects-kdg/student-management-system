package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;

import java.util.List;

public interface JsonWriterService {
    void writeStudents(List<Student> students);

    void writeCourses(List<Course> students);
}

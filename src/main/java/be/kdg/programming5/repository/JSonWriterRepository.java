package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;
import java.util.List;

public interface JSonWriterRepository {
    void writeStudents(List<Student> students);

    void writeCourses(List<Course> students);
}

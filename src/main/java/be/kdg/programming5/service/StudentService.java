package be.kdg.programming5.service;

import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Student;
import org.springframework.data.domain.Page;

import java.time.LocalDate;
import java.util.List;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 07 07/10/2022
 */
public interface StudentService {
    Student getStudentById(Long StudentId);

    List<Student> getAllStudents();

    void removeStudent(Long studentId);

    void updateStudent(Long id, String firstName, String lastName, Gender gender, LocalDate dob, String email);

    Student addStudent(String firstName, String lastName, Gender gender, LocalDate dob, String email);

    List<Student> getStudentByName(String word);

    Page<Student> getStudentsPage(int pageNumber, int limit);


    void register(Long userId, String firstName, String lastName, Gender gender, LocalDate birthdate, String email);

    List<Student> searchStudents(String name);

    Student getStudentWithGroupAndCourses(Long studentId);

    String getDefaultPassword();

    Student getStudentIdByUserId(Long userId);
    Student getStudentByUsername(String username);
}
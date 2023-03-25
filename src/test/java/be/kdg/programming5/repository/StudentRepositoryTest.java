package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

public class StudentRepositoryTest {
    private final StudentRepository studentRepository;


    private Student student1;
    private Student student2;

    public StudentRepositoryTest(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @BeforeEach
    void init() {
        student1 = new Student("John", "Doe", Gender.MALE, LocalDate.of(2000, 1, 1), "john.doe@test.com");
        student2 = new Student("Jane", "Doe", Gender.FEMALE, LocalDate.of(2002, 2, 2), "jane.doe@test.com");

        studentRepository.save(student1);
        studentRepository.save(student2);
    }


    @Test
    @DisplayName("Test find student by ID")
    void findStudentById() {
        Student foundStudent = studentRepository.findStudentById(student1.getId());

        Assertions.assertEquals(student1, foundStudent);
    }

    @Test
    @DisplayName("Test find student by ID with group and courses")
    void testFindStudentByIdAndGroupAndCourses() {
        Student foundStudent = studentRepository.findStudentByIdAndGroupAndCourses(student1.getId());

        Assertions.assertEquals(student1, foundStudent);
        Assertions.assertNotNull(foundStudent.getGroup());
        Assertions.assertNotNull(foundStudent.getCourses());
    }

    @Test
    @DisplayName("Test find students by first name or last name")
    void testFindStudentsByFirstNameOrLastName() {
        List<Student> foundStudents = studentRepository.findStudentsByFirstNameContainsIgnoreCaseOrLastNameContainsIgnoreCase("John", "Doe");

        Assertions.assertEquals(1, foundStudents.size());
        Assertions.assertTrue(foundStudents.contains(student1));
    }

    @Test
    @DisplayName("Test update student")
    void testUpdateStudent() {
        studentRepository.update(student1.getId(), "Johnathan", "Doyle", Gender.MALE, LocalDate.of(1999, 12, 31), "johnathan.doyle@test.com");

        Student updatedStudent = studentRepository.findStudentById(student1.getId());

        Assertions.assertEquals("Johnathan", updatedStudent.getFirstName());
        Assertions.assertEquals("Doyle", updatedStudent.getLastName());
        Assertions.assertEquals(Gender.MALE, updatedStudent.getGender());
        Assertions.assertEquals(LocalDate.of(1999, 12, 31), updatedStudent.getBirthdate());
        Assertions.assertEquals("johnathan.doyle@test.com", updatedStudent.getEmail());
    }

//    @Test
//    @DisplayName("Test register new student")
//    void testRegisterStudent() {
//        studentRepository.register(3L, "Sarah", "Smith", Gender.FEMALE, LocalDate.of(2003, 3, 3), "sarah.smith@test.com");
//
//        Student registeredStudent = studentRepository.findStudentById(3L);
//
//        Assertions.assertEquals("Sarah", registeredStudent.getFirstName());
//        Assertions.assertEquals("Smith", registeredStudent.getLastName());
//        Assertions.assertEquals(Gender.FEMALE, registeredStudent.getGender());
//        Assertions.assertEquals(LocalDate.of(2003, 3,
}
package be.kdg.programming5.service;

import be.kdg.programming5.domain.Student;
import be.kdg.programming5.repository.StudentRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class StudentServiceTest {
    @Autowired
    private StudentService sut;
    @Autowired
    private StudentRepository studentRepository;

    @BeforeAll
    void setup() {
        var student1 = new Student("Bob", "Smith", null, "bsmith@gmail.com");
        var student2 = new Student("Ashely", "Martens", null, "martens@gmail.com");
        var student3 = new Student("Ashely", "Brandon", null, "martens@gmail.com");
        var students = new ArrayList<>(List.of(student1, student2, student3));

        studentRepository.saveAll(students);
    }


    @Test
    void searchStudentsShouldFindStudentsEitherByFirstNameOrLastNameCaseInsensitiveIfSearchValueExists() {
        // Arrange - given
        var searchValue = "asHeLy";

        // Act - when
        var returnedStudent = sut.searchStudents(searchValue);

        // Assert - then
        assertNotNull(returnedStudent);
        assertTrue(returnedStudent.stream().anyMatch(student -> student.getFirstName().equals("Ashely")));
        assertThat(returnedStudent.size()).isGreaterThanOrEqualTo(2);
        assertTrue(returnedStudent.stream().anyMatch(student -> Objects.equals(student.getLastName(), "Martens")));
        assertTrue(returnedStudent.stream().anyMatch(student -> Objects.equals(student.getLastName(), "Brandon")));
//
    }

    @Test
    void searchStudentsShouldReturnEmptyIfSearchValueDoesNotExists() {
        // Arrange - given
        var searchValue = "ashLey";

        // Act - when
        var returnedStudent = sut.searchStudents(searchValue);

        // Assert - then
        assertFalse(returnedStudent.stream().anyMatch(student -> student.getFirstName().equals("Ashely")));
        assertThat(returnedStudent.size()).isEqualTo(0);

    }
}
package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Group;
import be.kdg.programming5.domain.Student;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@AutoConfigureMockMvc(addFilters = false)
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Profile("repository-test")
public class StudentRepositoryTest {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private GroupRepository groupRepository;
    private Student student1;
    private Student student2;


    @BeforeAll
    void init() {
        student1 = new Student("John", "Doe", Gender.MALE, LocalDate.of(2000, 1, 1), "john.doe@test.com");
        student2 = new Student("Jane", "Doe", Gender.FEMALE, LocalDate.of(2002, 2, 2), "jane.doe@test.com");

        studentRepository.save(student1);
        studentRepository.save(student2);
    }


    @Test
    void findStudentById() {
        var foundStudent = studentRepository.findStudentById(student1.getId());
        assertEquals(student1.getFirstName(), foundStudent.getFirstName());
    }

    @Test
    void findStudentByIdAndGroupAndCourses() {
        student1 = new Student("Bert", "Aurthur", Gender.MALE, LocalDate.of(2000, 12, 1), "bert@test.com");
        student2 = new Student("Janet", "Dome", Gender.FEMALE, LocalDate.of(2012, 2, 22), "janet.doe@test.com");

        var group1 = new Group("The Kings", 10);
        student1.setGroup(group1);
        group1.getStudents().add(student1);
        groupRepository.save(group1);
        studentRepository.save(student1);
        studentRepository.save(student2);
        var foundStudent = studentRepository.findStudentByIdAndGroupAndCourses(student1.getId());
        assertEquals(foundStudent.getFirstName(), "Bert");
        assertEquals(foundStudent.getGroup().getStudents().size(), 1);
        assertNotNull(foundStudent.getGroup());
        assertNotNull(foundStudent.getCourses());
    }

    @Test
    @Transactional
    void updateStudent() {
        studentRepository.update(student1.getId(), "Johnathan", "Doyle", Gender.MALE, LocalDate.of(1999, 12, 31), "johnathan.doyle@test.com");

        Student updatedStudent = studentRepository.findStudentById(student1.getId());

        assertEquals("Johnathan", updatedStudent.getFirstName());
        assertEquals("Doyle", updatedStudent.getLastName());
        assertEquals(Gender.MALE, updatedStudent.getGender());
        assertEquals(LocalDate.of(1999, 12, 31), updatedStudent.getBirthdate());
        assertEquals("johnathan.doyle@test.com", updatedStudent.getEmail());
    }

    @Test
    void findStudentsByFirstNameOrLastName() {
        List<Student> foundStudents = studentRepository.findStudentsByFirstNameContainsIgnoreCaseOrLastNameContainsIgnoreCase("JoHN", "dOe");

        assertEquals(2, foundStudents.size());
    }


}
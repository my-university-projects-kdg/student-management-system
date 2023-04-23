package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Group;
import be.kdg.programming5.domain.Student;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest
public class StudentRepositoryTest {

    @Autowired
    private StudentRepository sut;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private GroupRepository groupRepository;


    @Test
    void existsStudentByIdShouldReturnTrueWhenStudentIdExists() {
        // Arrange - given
        var studentId = sut.findAll().size() - 1L;

        // Act - when
        boolean expected = sut.existsStudentById(studentId);

        // Assert - then
        assertThat(studentId).isGreaterThan(0);
        assertThat(studentId).isLessThan(sut.findAll().size() + 1);
        assertTrue(expected);

        //assertThat(expected).isEqualTo(true);
    }

    @Test
    void existsStudentByIdShouldReturnFalseWhenStudentIdDoesNotExist() {
        // Arrange - given
        var studentId = sut.findAll().size() + 1L;

        // Act - when
        boolean expected = sut.existsStudentById(studentId);

        // Assert - then
        assertThat(studentId).isGreaterThan(0);
        assertFalse(expected);
    }

    @Test
    void findStudentByIdAndGroupAndCoursesShouldReturnStudentsWithTheirGroupAndCoursesIfStudentExists() {
        // Arrange - given
        var student = new Student("Celestina", "Ama", Gender.MALE, LocalDate.of(2021, 4, 1), "celestina@yahoo.com");
        var group = new Group("Test Group");
        var course = new Course("Test Course", "This is for testing only");

        student.setGroup(group);
        student.getCourses().add(course);

        courseRepository.save(course);
        groupRepository.save(group);
        sut.save(student);

        // Act - when
        var retrievedStudent = sut.findStudentByIdAndGroupAndCourses(student.getId());

        // Assert - then
        assertEquals(retrievedStudent.getId(), student.getId());
        assertEquals(retrievedStudent.getCourses().size(), student.getCourses().size());
        assertThat(retrievedStudent.getGroup().getName()).isEqualTo(student.getGroup().getName());
        assertNotNull(retrievedStudent.getGroup());
        assertNotNull(retrievedStudent.getCourses());

        // assertTrue(retrievedStudent.getCourses().contains(course));

        //Todo why does assertThat throws an error when comparing objects

    }

    @Test
    void findStudentByIdAndGroupAndCoursesShouldReturnStudentsWithNoGroupAndOrNoCoursesIfStudentExists() {
        // Arrange - given
        var student = new Student("Celestina", "Ama", Gender.MALE, LocalDate.of(2021, 4, 1), "celestina@yahoo.com");
        sut.save(student);

        // Act - when
        var retrievedStudent = sut.findStudentByIdAndGroupAndCourses(student.getId());

        // Assert - then
        assertEquals(retrievedStudent.getId(), student.getId());
        assertEquals(retrievedStudent.getCourses().size(), 0);
        assertNull(retrievedStudent.getGroup());

    }

    @Test
    void findStudentByIdAndGroupAndCoursesShouldReturnNullIfStudentDoesNotExists() {
        // Arrange - given
        var studentId = sut.findAll().size() + 1L;

        // Act - when
        var retrievedStudent = sut.findStudentByIdAndGroupAndCourses(studentId);

        // Assert - then
        assertThat(studentId).isGreaterThan(sut.findAll().size());
        assertNull(retrievedStudent);
    }

//    @Test
//    @Transactional
//    void updateStudent() {
//        sut.update(student1.getId(), "Johnathan", "Doyle", Gender.MALE, LocalDate.of(1999, 12, 31), "johnathan.doyle@test.com");
//
//        Student updatedStudent = studentRepository.findStudentById(student1.getId());
//
//        assertEquals("Johnathan", updatedStudent.getFirstName());
//        assertEquals("Doyle", updatedStudent.getLastName());
//        assertEquals(Gender.MALE, updatedStudent.getGender());
//        assertEquals(LocalDate.of(1999, 12, 31), updatedStudent.getBirthdate());
//        assertEquals("johnathan.doyle@test.com", updatedStudent.getEmail());
//    }


}
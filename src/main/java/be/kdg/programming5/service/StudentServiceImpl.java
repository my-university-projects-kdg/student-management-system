package be.kdg.programming5.service;

import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Group;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.repository.StudentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 07 07/10/2022
 */
@Service
@Profile("spring-data")
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    /**
     * Constructs a new StudentServiceImpl instance with the specified StudentRepository.
     *
     * @param studentRepository the StudentRepository instance to use
     */
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Retrieves the student with the specified ID ,
     * throws a RuntimeException if the student is not found.
     * Sets the student's group to a default group if it is null.
     *
     * @param studentId the ID of the student to retrieve
     * @return the retrieved student
     * @throws RuntimeException if the student is not found
     */
    @Override
    public Student getStudentById(Long studentId) {
        var student = studentRepository.findStudentById(studentId);
        if (student.getGroup() == null) {
            student.setGroup(Group.defaultGroup());
        }
        return student;
    }

    /**
     * Retrieves all students.
     *
     * @return a List of all students
     */
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


    /**
     * Adds a new student with the specified information.
     *
     * @param firstName the first name of the new student
     * @param lastName  the last name of the new student
     * @param gender    the gender of the new student
     * @param dob       the date of birth of the new student
     * @param email     the email address of the new student
     * @return the added student
     */
    @Override
    public Student addStudent(String firstName, String lastName, Gender gender, LocalDate dob, String email) {
        Student student = new Student(firstName, lastName, gender, dob, email);
        return studentRepository.save(student);
    }

    /**
     * Removes the student with the specified ID .
     *
     * @param studentId the ID of the student to remove
     */
    @Override
    public void removeStudent(Long studentId) {
        studentRepository.deleteById(studentId);
    }

    /**
     * Updates the information of the student with the specified ID.
     *
     * @param id        the ID of the student to update
     * @param firstName the new first name of the student
     * @param lastName  the new last name of the student
     * @param gender    the new gender of the student
     * @param dob       the new date of birth of the student
     * @param email     the new email address of the student
     */
    @Override
    @Transactional
    public void updateStudent(Long id, String firstName, String lastName, Gender gender, LocalDate dob, String email) {
        studentRepository.update(id, firstName, lastName, gender, dob, email);
//        new Student(firstName, lastName, gender, dob, email);
    }

    /**
     * Retrieves all students from the database whose first or last name contains the specified name.
     * It is case-insensitive
     *
     * @param name the name to search for
     * @return a List of students whose first or last name contains the specified name
     */
    @Override
    public List<Student> getStudentByName(String name) {
        String finalName = name.toLowerCase().trim();
        List<Student> studentList = studentRepository.findAll();
        return studentList.stream().filter(student -> student.getFirstName().toLowerCase().contains(finalName) || student.getLastName().toLowerCase().contains(finalName)).toList();
    }

    /**
     * Returns a page of students, with the specified page number and page size
     *
     * @param pageNumber the page number to retrieve
     * @param limit      the number of items per page
     * @return a page of students
     */
    @Override
    public Page<Student> getStudentsPage(int pageNumber, int limit) {
        return studentRepository.findAll(PageRequest.of(pageNumber, limit));
    }

    @Override
    @Transactional
    public void register(Long userId, String firstName, String lastName, Gender gender, LocalDate birthdate, String email) {
        studentRepository.register(userId, firstName, lastName, gender.name(), birthdate, email);
    }

    @Override
    public List<Student> searchStudents(String name) {
        return studentRepository.findStudentsByFirstNameContainsIgnoreCaseOrLastNameContainsIgnoreCase(name, name);
    }

    @Override
    public Student getStudentWithGroupAndCourses(Long studentId) {
        return studentRepository.findStudentByIdAndGroupAndCourses(studentId);
    }

    @Override
    public String getDefaultPassword() {
        return "student";
    }

    @Override
    public Student getStudentIdByUserId(Long userId) {
        return studentRepository.findStudentByUserId(userId);
    }
    @Override
    public Student getStudentByUsername(String username){
        return studentRepository.findStudentByUsername(username);

    }
}


package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Student;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@Profile("spring-data")
public interface StudentRepository extends JpaRepository<Student, Long> {


    Student findStudentById(Long studentId);

    Student findStudentByEmailIgnoreCase(String email);

    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.group LEFT JOIN FETCH  s.courses WHERE s.id = :studentId")
    Student findStudentByIdAndGroupAndCourses(Long studentId);

    List<Student> findStudentsByFirstNameContainsIgnoreCaseOrLastNameContainsIgnoreCase(String firstName, String lastName);

    @Modifying
    @Query("UPDATE Student u SET u.firstName = ?2, u.lastName = ?3 ,u.gender = ?4, u.birthdate = ?5 ,u.email = ?6 WHERE u.id = ?1")
    void update(Long id, String firstName, String lastName, Gender gender, LocalDate dob, String email);

    boolean existsStudentById(Long studentId);


    @Modifying
    @Query(value = "INSERT INTO students(user_id,firstName,lastName,gender,birthdate,email)VALUES (:userId,:firstName,:lastName,:gender,:birthdate,:email)", nativeQuery = true)
    void register(Long userId, String firstName, String lastName, String gender, LocalDate birthdate, String email);

    Student findStudentByUserId(long userId);

    @Query(value = "SELECT s FROM Student s LEFT JOIN FETCH s.user u WHERE u.username = :username")
    Student findStudentByUsername(String username);

}
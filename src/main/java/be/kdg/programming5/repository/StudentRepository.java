package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Student;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;

@Repository
@Profile("spring-data")
public interface StudentRepository extends JpaRepository<Student, Long> {


    @Query(value = "select s from students s where s.lastName like('%?%')or s.firstname like('%?%')", nativeQuery = true)
    Student findStudentByName(String word);

    Student findStudentByFirstNameContainsIgnoreCaseAndLastNameContainsIgnoreCase(String firstName, String lastName);

    @Modifying
    @Query("update Student u set u.firstName = ?2, u.lastName = ?3 ,u.gender = ?4, u.birthdate = ?5 ,u.email = ?6 where u.id = ?1")
    void update(Long id, String firstName, String lastName, Gender gender, LocalDate dob, String email);

    Boolean existsStudentById(Long studentId);

}

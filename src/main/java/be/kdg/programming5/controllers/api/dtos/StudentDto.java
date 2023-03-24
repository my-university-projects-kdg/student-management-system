package be.kdg.programming5.controllers.api.dtos;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Group;
import be.kdg.programming5.domain.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
public class StudentDto {
    private Long id;
    private String firstName;
    private String lastName;
    private Gender gender;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthdate;
    private String email;
    private User user;
    private StudentGroupDto group;
    private Set<StudentCoursesDto> courses;

    public StudentDto(String firstName, String lastName, Gender gender, LocalDate birthdate, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthdate = birthdate;
        this.email = email;
    }

    public StudentDto(Long id, String firstName, String lastName, Gender gender, LocalDate birthdate, String email, StudentGroupDto group, Set<StudentCoursesDto> courses) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthdate = birthdate;
        this.email = email;
        this.group = group;
        this.courses = courses;
    }

    public StudentDto(Long id, String firstName, String lastName, Gender gender, LocalDate birthdate, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthdate = birthdate;
        this.email = email;
    }


    @Override
    public String toString() {
        return "StudentDto{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", gender=" + gender +
                ", birthdate=" + birthdate +
                ", email='" + email + '\'' +
                ", group=" + group +
                ", courses=" + courses +
                '}';
    }


}

package be.kdg.programming5.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 07 07/10/2022
 */

@Getter
@AllArgsConstructor
@Entity(name = "Student")
@Table(name = "students")
//, uniqueConstraints = {@UniqueConstraint(name = "student_email_unique", columnNames = "email")})
public class Student implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;
    @Column(name = "firstname", nullable = false, columnDefinition = "text")
    private String firstName;
    @Column(name = "lastname", nullable = false, columnDefinition = "text")
    private String lastName;
    @Column(name = "gender")
    @Enumerated(value = EnumType.STRING)
    private Gender gender;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "birthdate")
    private LocalDate birthdate;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnoreProperties("student")
    private User user;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "group_id")
    private Group group;
    @Column(name = "email")
    private String email;
    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.DETACH,
            CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(name = "students_courses", joinColumns = {
            @JoinColumn(name = "student_id")}, inverseJoinColumns = {@JoinColumn(name = "course_id")})
    private Set<Course> courses = new HashSet<>();


    public Student(String firstName, String lastName,
                   Group group, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.group = group;
        this.email = email;

    }

    public Student() {

    }

    public Student(Long id, String firstName, String lastName, Gender gender,
                   LocalDate birthdate, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthdate = birthdate;
        this.email = email;

    }

    public Student(String firstName, String lastName, Gender gender, LocalDate dob, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthdate = dob;
        this.email = email;

    }


    public boolean hasCourse(Course course) {
        return courses.stream().noneMatch(studentCourse -> Objects.equals(studentCourse.getId(), course.getId()));
    }

    public void addCourse(Course course) {
        if (courses == null) {
            courses = new HashSet<>();
        }
        courses.add(course);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public void setGroup(Group group) {
        this.group = group;
        if (group != null) {
            group.addStudent(this);
        }
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
        courses.forEach(course -> course.addStudent(this));
    }

    @Override
    public String toString() {
        return String.format("--Students--\nid - %d\nfirstName - %s\nlastName - %s\ngender - %s\nbirthdate - %s\ngroup - %s\nemail - %s\ncourses - %s\n"
                , id, firstName, lastName, gender, birthdate, group, email, (courses != null ? courses : "NOT ENROLLED IN ANY COURSE"));
//                ", lastName='" + lastName + '\'' +
//                ", gender=" + gender +
//                ", birthdate=" + birthdate +
//                ", group=" + (group != null ? group : "NO GROUP") +
//                ", email='" + email + '\'' +
//                ", courses=" + (courses != null ? courses : "NOT ENROLLED IN ANY COURSE")+
//                '}');
    }


}

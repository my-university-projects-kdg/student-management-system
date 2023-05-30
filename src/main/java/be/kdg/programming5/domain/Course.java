package be.kdg.programming5.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 07 07/10/2022
 */


@Getter

@Entity(name = "Course")
@Table(name = "courses")
@NoArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//, generator = "course_sequence"
    @Column(name = "id", updatable = false)
    private Long id;
    @Column(name = "registration_date", columnDefinition = "DATE DEFAULT CURRENT_DATE")
    private LocalDate registrationDate;

    @Column(name = "name", nullable = false, unique = true)
    private String name;
    @Column(name = "description")
    private String description;
    @JsonSerialize
    @ManyToMany(mappedBy = "courses", fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    private Set<Student> students;


    /**
     * Creates a new Course instance with the given parameters.
     *
     * @param id               the id of the course
     * @param registrationDate the date the course was registered
     * @param name             the name of the course
     * @param description      the description of the course
     * @param students         the set of students enrolled in the course
     */
    public Course(Long id, LocalDate registrationDate, String name, String description, Set<Student> students) {
        this.id = id;
        this.registrationDate = registrationDate;
        this.name = name;
        this.description = description;
        this.students = students;
    }

    /**
     * Creates a new Course instance with the given name and description. The registration date is set to the current date.
     *
     * @param name        the name of the course
     * @param description the description of the course
     */
    public Course(String name, String description) {
        this.name = name;
        this.description = description;
        registrationDate = LocalDate.now();
    }

    public Course(String name, String description, LocalDate registrationDate) {
        this.name = name;
        this.description = description;
        this.registrationDate = registrationDate;
    }

    /**
     * Creates a new Course instance with the given id, name and description. The registration date is set to the current date.
     *
     * @param id          the id of the course
     * @param name        the name of the course
     * @param description the description of the course
     */
    public Course(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        registrationDate = LocalDate.now();
    }

    /**
     * Sets the id of the course.
     *
     * @param id the id of the course
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Sets the registration date of the course.
     *
     * @param registrationDate the date the course was registered
     */
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    /**
     * Sets the name of the course.
     *
     * @param name the name of the course
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the description of the course.
     *
     * @param description the description of the course
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets the set of students enrolled in the course.
     *
     * @param students the set of students enrolled in the course
     */
    public void setStudents(Set<Student> students) {
        this.students = students;
        students.forEach(this::addStudent);
    }

    public void addStudent(Student student) {
        if (students == null) {
            students = new HashSet<>();
        }
        students.add(student);
        student.getCourses().add(this);
    }


    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", registrationDate=" + registrationDate +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
//				", students=" + (students != null ? students : "NO STUDENT ENROLLED FOR THIS COURSE") +
                '}';
    }
}
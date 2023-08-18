package be.kdg.programming5.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.*;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 07 07/10/2022
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Group")
@Table(name = "groups",
        uniqueConstraints = @UniqueConstraint(columnNames = {"name"}, name = "uk_name"))
public class Group {
    /**
     * The unique identifier of the group.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The name of the group.
     */
    @Column(columnDefinition = "varchar(255) default 'UNKNOWN'", name = "name")
    private String name;

    /**
     * The number of seats available in the group.
     */
    @Column(name = "seats", nullable = false)
    private int seats;

    /**
     * The set of students who are members of the group.
     */
    @JsonSerialize
    @OneToMany(mappedBy = "group", fetch = FetchType.EAGER)
    private Set<Student> students = new HashSet<>();

    /**
     * Creates a new Group object with the specified name and number of seats.
     *
     * @param name  the name of the group.
     * @param seats the number of seats available in the group.
     */
    public Group(String name, int seats) {
        this.name = name;
        this.seats = seats;
    }

    /**
     * Creates a new Group object with the specified name.
     *
     * @param name the name of the group.
     */
    public Group(String name) {
        this.name = name;
    }

    /**
     * Creates a new Group object with the specified id, name, and number of seats.
     *
     * @param id    the unique identifier of the group.
     * @param name  the name of the group.
     * @param seats the number of seats available in the group.
     */
    public Group(Long id, String name, int seats) {
        this.id = id;
        this.name = name;
        this.seats = seats;
    }

    /**
     * Returns the default Group object.
     *
     * @return the default Group object.
     */
    public static Group defaultGroup() {
        return new Group(0L, "UNKNOWN", 0);
    }

    /**
     * Adds a student to the group.
     *
     * @param student the student to be added to the group.
     */
    public void addStudent(Student student) {
        if (this.students == null) {
            this.students = new HashSet<>();
        }
        this.students.add(student);
    }

    /**
     * Returns a string representation of the Group object.
     *
     * @return a string representation of the Group object.
     */
    @Override
    public String toString() {
        return "Group{" + "id=" + id + ", name='" + name + '\'' + ", seats=" + seats + '}';
    }

}

package be.kdg.programming5.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Group")
@Table(name = "groups")

public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "varchar(255) default 'UNKNOWN'", name = "name")
    private String name;
    @Column(name = "seats", nullable = false)
    private int seats;
    //    @OneToMany(mappedBy = "group",cascade = CascadeType.ALL)
    @JsonSerialize
    @OneToMany(mappedBy = "group" ,fetch = FetchType.EAGER)
    private Set<Student> students = new HashSet<>();

    public Group(String name, int seats) {
        this.name = name;
        this.seats = seats;
    }


    public Group(String name) {
        this.name = name;
    }

    public Group(Long id, String name, int seats) {
        this.id = id;

        this.name = name;
        this.seats = seats;
    }

    public static Group defaultGroup() {
        return new Group(0L, "UNKNOWN", 0);
    }


    public void addStudent(Student student) {
        if (this.students == null) {
            this.students = new HashSet<>();
        }
        this.students.add(student);

    }

    @Override
    public String toString() {
        return "Group{" + "id=" + id + ", name='" + name + '\'' + ", seats=" + seats +
//                ", students=" +(students == null ? "NO STUDENT" :students )+

                '}';
    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Group group = (Group) o;
//        return seats == group.seats && id.equals(group.id) && name.equals(group.name);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, name, seats, students);
//    }

    public boolean hasStudent(Student student) {
        return students.stream().anyMatch(s -> Objects.equals(s.getId(), student.getId()));
    }
}

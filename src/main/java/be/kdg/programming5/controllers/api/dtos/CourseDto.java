package be.kdg.programming5.controllers.api.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
public class CourseDto {


    private Long id;


    private String name;
    private String description;
    private LocalDate registrationDate;
    private Set<CourseStudentDto> students;

    public CourseDto(Long id, String name, String description, LocalDate registrationDate, Set<CourseStudentDto> students) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.registrationDate = registrationDate;
        this.students = students;
    }
}

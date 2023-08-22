package be.kdg.programming5.controllers.api.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class CourseDto {
    private Long id;
    @NotBlank(message = "course name is mandatory")
    private String name;
    @NotBlank(message = "course description is mandatory")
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

    public CourseDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}

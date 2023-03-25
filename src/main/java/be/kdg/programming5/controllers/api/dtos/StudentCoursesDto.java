package be.kdg.programming5.controllers.api.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
public class StudentCoursesDto {
    private Long id;
    private String name;
    private String description;
    private LocalDate registrationDate;

    public StudentCoursesDto(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public StudentCoursesDto() {
    }
}

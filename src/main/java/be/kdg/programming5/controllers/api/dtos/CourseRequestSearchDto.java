package be.kdg.programming5.controllers.api.dtos;

import lombok.Getter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@Getter
@ToString
public class CourseRequestSearchDto {
    private final Long id;
    @NotBlank(message = "course name is mandatory")
    private String name;

    public CourseRequestSearchDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}

package be.kdg.programming5.controllers.api.dtos;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

@Setter
@Getter
public class NewCourseDto {
    @NotBlank(message = "course name is mandatory")

    private String name;
    @NotBlank(message = "course description is mandatory")
    private String description;

    public NewCourseDto(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

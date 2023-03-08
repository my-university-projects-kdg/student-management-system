package be.kdg.programming5.controllers.mvc.viewmodels;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class CourseViewModel {

    private LocalDate registrationDate;

    private Set<StudentViewModel> students;
    private Long id;
    @NotBlank(message = "course name is mandatory")

    private String name;
    @NotBlank(message = "course description is mandatory")
    private String description;

    public CourseViewModel(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.registrationDate = LocalDate.now();
    }

    public CourseViewModel(Long id, String name, String description, LocalDate registrationDate, Set<StudentViewModel> students) {
        this.registrationDate = registrationDate;
        this.students = students;
        this.id = id;
        this.name = name;
        this.description = description;
    }

}

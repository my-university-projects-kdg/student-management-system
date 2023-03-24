package be.kdg.programming5.controllers.api.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

@Setter
@Getter
@AllArgsConstructor
public class GroupDto {
    private Long id;
    @NotBlank(message = "Group name is mandatory")
    private String name;
//    @Size(min = 1, max = 10, message = "must be between 1 and 10")
    private int seats;



}

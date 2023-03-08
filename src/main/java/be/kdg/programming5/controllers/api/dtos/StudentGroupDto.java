package be.kdg.programming5.controllers.api.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentGroupDto {
    private Long id;
    private String name;
    private int seats;

    public StudentGroupDto(Long id, String name, int seats) {
        this.id = id;
        this.name = name;
        this.seats = seats;
    }
}

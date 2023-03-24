package be.kdg.programming5.controllers.api.dtos;

import be.kdg.programming5.domain.Gender;
import lombok.Getter;
import lombok.Setter;
import org.checkerframework.common.aliasing.qual.Unique;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;

@Getter
@Setter

public class NewStudentDto {

    @NotBlank(message = "first name is mandatory")
    @Size(min = 3, max = 25, message = "length must be between  between {min} and {max}")
    private String firstName;

    @NotBlank(message = "last name is mandatory")
    @Size(min = 3, max = 25, message = "length must be between  between {min} and {max}")
    private String lastName;
    private Gender gender;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "birthday is mandatory")
    @Past(message = "your birthday should be in the past")
    private LocalDate birthdate;

    @Email
    @NotBlank(message = "email cannot be empty")
    private String email;
    @NotBlank(message = "username cannot be empty")
    private String username;
    @Size(min = 4, message = "password length must be greater than 4")
    private String password;
    @Size(min = 4, message = "password length must be greater than 4")
    private String confirmPassword;


    public NewStudentDto(String firstName, String lastName, Gender gender, LocalDate birthdate, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthdate = birthdate;
        this.email = email;
    }

}

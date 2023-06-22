package be.kdg.programming5.controllers.api.dtos;

import be.kdg.programming5.domain.Gender;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Getter
@Setter
public class RegisterDto {
    private Long id;
    @NotBlank(message = "first name is mandatory")
    @Size(min = 3, max = 25, message = "length must be between  between {min} and {max}")
    private String firstName;

    @NotBlank(message = "last name is mandatory")
    @Size(min = 3, max = 25, message = "length must be between  between {min} and {max}")
    private String lastName;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    @Email
    @NotBlank(message = "email cannot be empty")
    private String email;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Past(message = "your birthday should be in the past")
    private LocalDate dob;

    @Size(min = 4, message = "password length must be greater than 4")
    private String password;
    @Size(min = 4, message = "password length must be greater than 4")
    private String confirmPassword;

    public RegisterDto(Long id, String firstName, String lastName, Gender gender, String email, LocalDate dob, String password, String confirmPassword) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        this.dob = dob;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }
}

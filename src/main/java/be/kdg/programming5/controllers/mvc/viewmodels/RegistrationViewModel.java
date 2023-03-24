package be.kdg.programming5.controllers.mvc.viewmodels;

import be.kdg.programming5.domain.Gender;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.checkerframework.common.aliasing.qual.Unique;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 28/10/2022 12:49
 */
@Getter
@Setter
@NoArgsConstructor
public class RegistrationViewModel {
    private Long id;
    @NotBlank(message = "first name is mandatory")
    @Size(min = 3, max = 25, message = "length must be between  between {min} and {max}")
    private String firstName;

    @NotBlank(message = "last name is mandatory")
    @Size(min = 3, max = 25, message = "length must be between  between {min} and {max}")
    private String lastName;
    private Gender gender;
    @Email
    @NotBlank(message = "email cannot be empty")
    private String email;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "birthday is mandatory")
    @Past(message = "your birthday should be in the past")
    private LocalDate dob;
    @NotBlank(message = "username cannot be empty")
    @Unique
    private String username;
    @Size(min = 4, message = "password length must be greater than 4")
    private String password;
    @Size(min = 4, message = "password length must be greater than 4")
    private String confirmPassword;

}

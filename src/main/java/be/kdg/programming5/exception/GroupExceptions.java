package be.kdg.programming5.exception;

import be.kdg.programming5.domain.Student;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NO_CONTENT)
public class GroupExceptions extends RuntimeException {
    public GroupExceptions(String message, Student student) {
        super(message);
    }
}

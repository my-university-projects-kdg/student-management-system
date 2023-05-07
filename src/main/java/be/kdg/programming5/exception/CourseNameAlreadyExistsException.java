package be.kdg.programming5.exception;

public class CourseNameAlreadyExistsException extends RuntimeException {
    public CourseNameAlreadyExistsException(String message) {
        super(message);
    }
}

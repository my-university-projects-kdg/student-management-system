package be.kdg.programming5.service;


public interface      StudentCourseService {
    Boolean existCourse(Long courseId);

    Boolean existStudent(Long studentId);

    void removeStudentFromCourse(Long courseId, Long studentId);

    void addStudentToCourse(Long courseId, Long studentId);

    boolean existsStudentAndCourse(Long studentId, Long courseId);
}

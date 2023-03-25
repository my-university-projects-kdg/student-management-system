package be.kdg.programming5.service;

public interface StudentGroupService {
    void addStudentToGroup(Long studentId, Long groupId);

    void removeStudentFromGroup(Long studentId, Long groupId);

    boolean existsStudentAndGroup(Long studentId, Long groupId);
}

package be.kdg.programming5.service;

public interface StudentGroupService {
    void addStudentToGroup(Long studentId, String groupName);

    void removeStudentFromGroup(Long studentId);
}

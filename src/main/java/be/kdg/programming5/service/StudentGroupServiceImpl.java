package be.kdg.programming5.service;

import be.kdg.programming5.repository.StudentGroupRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@Profile("spring-data")
public class StudentGroupServiceImpl implements StudentGroupService {
    private final StudentGroupRepository studentGroupRepository;

    private final StudentService studentService;
    private final GroupService groupService;

    public StudentGroupServiceImpl(StudentGroupRepository studentGroupRepository, StudentService studentService, GroupService groupService
    ) {
        this.studentGroupRepository = studentGroupRepository;
        this.studentService = studentService;
        this.groupService = groupService;
    }

    @Override
    public void addStudentToGroup(Long studentId, Long groupId) {
        studentGroupRepository.addStudentToGroup(studentId, groupId);
    }
    @Override
    public void removeStudentFromGroup(Long studentId, Long groupId) {
        studentGroupRepository.removeStudentFromGroup(studentId, groupId);
    }

    @Override
    public boolean existsStudentAndGroup(Long studentId, Long groupId) {
        return studentService.getStudentById(studentId) != null &&
                groupService.getGroupById(groupId) != null;
    }
}

package be.kdg.programming5.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@Profile("spring-data")
public class StudentGroupServiceImpl implements StudentGroupService {


    private final StudentService studentService;
    private final GroupService groupService;

    public StudentGroupServiceImpl(StudentService studentService, GroupService groupService
    ) {
        this.studentService = studentService;
        this.groupService = groupService;
    }


    @Override
    public void addStudentToGroup(Long studentId, Long groupId) {
        var student = studentService.getStudentById(studentId);
        var group = groupService.getGroupById(groupId);
        if (student != null) {
            group.getStudents().removeIf(s -> Objects.equals(s.getId(), student.getId()));
            student.setGroup(null);
            group.addStudent(student);
            student.setGroup(group);
            studentService.updateStudent(
                    student.getId(), student.getFirstName(), student.getLastName(),
                    student.getGender(), student.getBirthdate(), student.getEmail()
            );
        }
    }

    @Override
    public void removeStudentFromGroup(Long studentId, Long groupId) {
        var student = studentService.getStudentById(studentId);
        var group = groupService.getGroupByName(student.getGroup().getName());
        group.getStudents().removeIf(s -> Objects.equals(s, student));
        student.setGroup(null);
        studentService.updateStudent(student.getId(), student.getFirstName(), student.getLastName(), student.getGender(), student.getBirthdate(), student.getEmail());

    }

    @Override
    public boolean existsStudentAndGroup(Long studentId, Long groupId) {
        return studentService.getStudentById(studentId) != null &&
                groupService.getGroupById(groupId) != null;
    }
}

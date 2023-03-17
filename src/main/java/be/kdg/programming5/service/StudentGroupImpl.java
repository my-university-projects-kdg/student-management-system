package be.kdg.programming5.service;

import be.kdg.programming5.domain.Group;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.service.GroupService;
import be.kdg.programming5.service.StudentGroupService;
import be.kdg.programming5.service.StudentService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@Profile("spring-data")
public class
StudentGroupImpl implements StudentGroupService {


    private final StudentService studentService;
    private final GroupService groupService;

    public StudentGroupImpl(StudentService studentService, GroupService groupService
    ) {
        this.studentService = studentService;
        this.groupService = groupService;
    }


    @Override
    public void addStudentToGroup(Long studentId, String groupName) {
        var student = studentService.getStudentById(studentId);
        var group = groupService.getGroupByName(groupName);
        if (student != null) {
            group.getStudents().removeIf(s -> Objects.equals(s.getId(), student.getId()));
            student.setGroup(null);
            group.addStudent(student);
            student.setGroup(group);
            studentService.updateStudent(student.getId(), student.getFirstName(), student.getLastName(), student.getGender(), student.getBirthdate(), student.getEmail());
        }


    }

    @Override
    public void removeStudentFromGroup(Long studentId) {
        var student = studentService.getStudentById(studentId);
        Group group = groupService.getGroupByName(student.getGroup().getName());
        group.getStudents().removeIf(s -> Objects.equals(s, student));
        student.setGroup(null);
        studentService.updateStudent(student.getId(), student.getFirstName(), student.getLastName(), student.getGender(), student.getBirthdate(), student.getEmail());

    }
}

package be.kdg.programming5.service;

import be.kdg.programming5.domain.Group;
import be.kdg.programming5.repository.GroupRepository;
import be.kdg.programming5.repository.StudentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
@Profile("spring-data")
public class GroupServiceImpl implements GroupService {
    private final GroupRepository groupRepository;
    private final StudentRepository studentRepository;

    public GroupServiceImpl(GroupRepository groupRepository, StudentRepository studentRepository) {

        this.groupRepository = groupRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public Group getGroupById(Long groupId) {
        return groupRepository.findGroupByIdAndStudents(groupId);
    }

    @Override

    public List<Group> getAllGroup() {
        return groupRepository.findAll();
    }

    @Override
    public Group addGroup(String name, int seats) {
        Group group = new Group(name, seats);
        groupRepository.save(group);
        return group;
    }

    public void deleteGroupById(Long groupId) {
        Group group = groupRepository.findById(groupId).
                orElseThrow(() -> new EntityNotFoundException("Group not found"));
        var students = group.getStudents();
        students.forEach(student -> {
            student.setGroup(null);
            studentRepository.save(student);
        });

        groupRepository.delete(group);
    }

    @Override
    public List<Group> searchCourse(String searchValue) {
       return groupRepository.findGroupByNameContainingIgnoreCase(searchValue);
    }

    @Override
    public Group getGroupByName(String courseName) {
        return groupRepository.findGroupByName(courseName);
    }

}

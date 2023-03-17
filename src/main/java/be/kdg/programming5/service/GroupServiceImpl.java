package be.kdg.programming5.service;

import be.kdg.programming5.domain.Group;
import be.kdg.programming5.repository.GroupRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("spring-data")
public class GroupServiceImpl implements GroupService {
    private final GroupRepository groupRepository;

    public GroupServiceImpl(GroupRepository groupRepository) {

        this.groupRepository = groupRepository;
    }

    @Override
    public Group getGroupById(Long groupId) {
        return groupRepository.findGroupByIdAndStudents(groupId);
    }

    @Override

    public List<Group> getAllGroup() {
        return
                groupRepository.findAll();
    }

    @Override
    public Group addGroup(String name, int seats) {
        Group group = new Group(name, seats);
        groupRepository.save(group);
        return group;
    }


    @Override
    public Group getGroupByName(String courseName) {
        return groupRepository.findGroupByName(courseName);
    }
}

package be.kdg.programming5.service;

import be.kdg.programming5.domain.Group;

import java.util.List;

public interface GroupService {
    Group getGroupById(Long groupId);

    List<Group> getAllGroup();

    Group addGroup(String name, int seats);

    Group getGroupByName(String courseName);

    void deleteGroupById(Long groupId);

    List<Group> searchCourse(String searchValue);
}

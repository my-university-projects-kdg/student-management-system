package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Group;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("spring-data")
public interface GroupRepository extends JpaRepository<Group, Long> {
    Group findGroupByName(String name);

    @Query("SELECT c FROM Group c LEFT JOIN FETCH c.students WHERE c.id = ?1")
    Group findGroupByIdAndStudents(Long groupId);

    List<Group>findGroupByNameContainingIgnoreCase(String name);


}

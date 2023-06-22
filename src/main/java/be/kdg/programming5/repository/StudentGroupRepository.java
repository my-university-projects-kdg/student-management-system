package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentGroupRepository extends JpaRepository<Group, Long> {


    @Modifying
    @Query(value = "UPDATE students s SET group_id= :groupId WHERE  s.id = :studentId", nativeQuery = true)
    void addStudentToGroup(@Param("studentId") Long studentId, @Param("groupId") Long groupId);

    @Modifying
    @Query(value = "UPDATE students SET group_id = null WHERE id = :studentId AND group_id = :groupId", nativeQuery = true)
    void removeStudentFromGroup(@Param("studentId") Long studentId, @Param("groupId") Long groupId);

}
package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Course;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
@Profile("spring-data")
public interface CourseRepository extends JpaRepository<Course, Long> {
    Course findCourseByName(String courseName);

    @Query("select course from Course course where upper(course.name) like upper(concat('%', :searchValue, '%')) or upper(course.description) like upper(concat('%', :searchValue, '%'))")
    List<Course> findCourseByNameOrDescription(@Param("searchValue") String searchValue);

    @Modifying
    @Query("update Course c set c.name =:name ,c.description=:description where c.id=:id ")
    void updateCourse(Long id, String name, String description);

    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.students WHERE c.id = ?1")
    Course findCourseByIdAndStudents(Long courseId);

    @Modifying
    @Query(value = "DELETE FROM students_courses sc WHERE sc.course_id = :courseId", nativeQuery = true)
    void deleteCourseWithoutStudents(@Param("courseId") Long courseId);

    @Modifying
    @Query(value = "DELETE FROM courses WHERE id = :courseId", nativeQuery = true)
    void deleteCourseById(@Param("courseId") Long courseId);

    Boolean existsCourseById(Long courseId);

    @Modifying
    @Query(value = "DELETE FROM students_courses sc WHERE sc.student_id = :studentId AND course_id = :courseId", nativeQuery = true)
    void removeStudentFromCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    @Modifying
    @Query(value = "INSERT INTO students_courses(course_id ,student_id) values(:courseId,:studentId)",nativeQuery = true)
    void enrolledStudentsToCourse(@Param("courseId") Long courseId,@Param("studentId") Long studentId);
}



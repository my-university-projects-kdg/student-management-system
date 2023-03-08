package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseStudentRepository extends JpaRepository<Course, Long> {

    @Modifying
    @Query(value = "DELETE FROM students_courses sc WHERE sc.course_id = :courseId AND sc.student_id = :studentId", nativeQuery = true)
    void removeStudentFromCourse(@Param("courseId") Long courseId, @Param("studentId") Long studentId);

    @Modifying
    @Query(value = "INSERT INTO students_courses (student_id, course_id) VALUES (:studentId, :courseId)", nativeQuery = true)
    void addStudentToCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

}
package uk.ac.rhul.cs2800.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Student;

/**
 * Repository interface for Grade entity.
 */
public interface GradeRepository extends JpaRepository<Grade, Long> {
    /**
     * Finds a grade by student and module.
     *
     * @param student The student associated with the grade.
     * @param module  The module associated with the grade.
     * @return An Optional containing the grade if found, or empty if not.
     */
    Optional<Grade> findByStudentAndModule(Student student, Module module);
}

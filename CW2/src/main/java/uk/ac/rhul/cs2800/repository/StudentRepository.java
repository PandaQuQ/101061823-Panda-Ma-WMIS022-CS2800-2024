package uk.ac.rhul.cs2800.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.rhul.cs2800.model.Student;

/**
 * Repository for Student entities.
 *
 * @version 0.1
 * @since 2024-11-19
 */

public interface StudentRepository extends JpaRepository<Student, Long> {}


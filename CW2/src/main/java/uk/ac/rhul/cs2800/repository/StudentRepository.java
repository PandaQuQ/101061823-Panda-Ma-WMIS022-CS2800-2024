package uk.ac.rhul.cs2800.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.rhul.cs2800.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}


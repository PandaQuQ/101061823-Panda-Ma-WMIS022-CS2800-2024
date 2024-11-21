package uk.ac.rhul.cs2800.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import uk.ac.rhul.cs2800.model.Grade;

/**
 * Repository interface for managing Grade entities.
 */
@Repository
public interface GradeRepository extends CrudRepository<Grade, Long> {
    // Add custom query methods here, if needed.
}

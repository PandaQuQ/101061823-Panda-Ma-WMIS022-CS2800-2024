package uk.ac.rhul.cs2800.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.rhul.cs2800.model.Module;

/**
 * Repository for Module entities.
 *
 * @version 0.1
 * @since 2024-11-19
 */

public interface ModuleRepository extends JpaRepository<Module, Long> {
  /**
   * Finds a Module by its code.
   *
   * @param code The code of the Module.
   * @return An Optional containing the Module if found, or an empty Optional otherwise.
   */

  Optional<Module> findByCode(String code);
}

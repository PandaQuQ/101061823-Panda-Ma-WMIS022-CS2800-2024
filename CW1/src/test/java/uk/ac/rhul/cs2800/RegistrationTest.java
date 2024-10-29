package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;

/**
 * Test class for the Registration model, ensuring correct module retrieval and handling of
 * grades when no grades are available.
 * 
 * @version 0.1
 * @since 2024-10-29
 */
class RegistrationTest {
  private Registration registration;
  private Module module;
  private Student student;

  /**
   * Sets up a new Registration instance with a Student and Module before each test.
   */
  @BeforeEach
  void setUp() {
    student = new Student(1L, "John", "Doe", "jdoe", "jdoe@example.com");
    module = new Module("CS101", "Intro to CS", true);
    registration = new Registration(student, module);
  }

  /**
   * Tests that the module associated with the registration can be retrieved correctly.
   */
  @Test
  @DisplayName("Module retrieval should return the correct module")
  void testGetModule() {
    assertEquals(module, registration.getModule(),
        "The module retrieved should match the registered module.");
  }

  /**
   * Tests that an exception is thrown when attempting to get a grade with no grades available.
   */
  @Test
  @DisplayName("Throws exception when getting grade with no grades available")
  void testGetGradeNoGrades() {
    assertThrows(NoGradeAvailableException.class, registration::getGrade,
        "Should throw NoGradeAvailableException if no grades are available.");
  }
}

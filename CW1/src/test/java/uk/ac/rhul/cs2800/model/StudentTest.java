package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * Test class for the Student model, ensuring correct functionality for module registration, grade
 * management, and grade average calculations.
 * 
 * @version 0.1
 * @since 2024-10-27
 */
class StudentTest {
  private Student student;
  private Module module1;
  private Module module2;

  /**
   * Sets up a new Student and Module instance before each test.
   */
  @BeforeEach
  void setUp() {
    student = new Student(1L, "John", "Doe", "jdoe", "jdoe@example.com");
    module1 = new Module("CS101", "Intro to CS", true);
    module2 = new Module("MATH101", "Calculus", true);
    student.registerModule(module1); // Register module1 only for testing
  }

  /**
   * Tests registering a module and adding a grade without throwing an exception.
   */
  @Test
  @DisplayName("Registering a module should add it to the registrations list")
  void testRegisterModule() {
    student.registerModule(module2);
    assertDoesNotThrow(() -> student.addGrade(module2, new Grade(85)),
        "Student should be able to add a grade to the registered module.");
  }

  /**
   * Tests adding a grade to a registered module.
   * 
   * @throws NoRegistrationException if the student is not registered for the module.
   */
  @Test
  @DisplayName("Adding a grade to a registered module")
  void testAddGrade() throws NoRegistrationException {
    Grade grade = new Grade(85);
    student.addGrade(module1, grade);
    assertEquals(85, module1.getGrades().get(0).score, "Grade should be added to the module.");
  }

  /**
   * Tests computing the average of multiple grades.
   * 
   * @throws NoGradeAvailableException if there are no grades available.
   */
  @Test
  @DisplayName("Computing average with multiple grades")
  void testComputeAverageWithGrades() throws NoGradeAvailableException {
    module1.getGrades().add(new Grade(80));
    module1.getGrades().add(new Grade(90));
    assertEquals(85, student.computeAverage(), "Average should be correctly calculated.");
  }

  /**
   * Tests that an exception is thrown when computing the average with no grades.
   */
  @Test
  @DisplayName("Throws exception when computing average with no grades")
  void testComputeAverageNoGrades() {
    assertThrows(NoGradeAvailableException.class, student::computeAverage,
        "Should throw exception when no grades.");
  }

  /**
   * Tests retrieving the latest grade from a registered module.
   * 
   * @throws NoGradeAvailableException if there are no grades available.
   * @throws NoRegistrationException if the student is not registered for the module.
   */
  @Test
  @DisplayName("Retrieve the latest grade from a registered module")
  void testGetLatestGrade() throws NoGradeAvailableException, NoRegistrationException {
    module1.getGrades().add(new Grade(70));
    module1.getGrades().add(new Grade(90));
    assertEquals(90, student.getGrade(module1).score, "Latest grade should be retrieved.");
  }

  /**
   * Tests that an exception is thrown when retrieving a grade from an unregistered module.
   */
  @Test
  @DisplayName("Throws exception when retrieving grade from unregistered module")
  void testGetGradeFromUnregisteredModule() {
    assertThrows(NoRegistrationException.class, () -> student.getGrade(module2),
        "Should throw exception for unregistered module.");
  }

  /**
   * Tests that an exception is thrown when retrieving a grade from a module with no grades.
   */
  @Test
  @DisplayName("Throws exception when retrieving grade with no grades available")
  void testGetGradeNoGrades() {
    assertThrows(NoGradeAvailableException.class, () -> student.getGrade(module1),
        "Should throw exception when no grades are available.");
  }
}

package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test class for the Module class, validating functionality for setting and retrieving
 * module details, as well as handling grades.
 * 
 * @version 0.1
 * @since 2024-10-29
 */
class ModuleTest {
  private Module module;

  /**
   * Sets up a new Module instance before each test.
   */
  @BeforeEach
  void setUp() {
    module = new Module("CS101", "Intro to CS", true);
  }

  /**
   * Tests that the module code can be set and retrieved correctly.
   */
  @Test
  @DisplayName("Test getting and setting module code")
  void testModuleCode() {
    assertEquals("CS101", module.getCode(), "Module code should be CS101.");
    module.setCode("CS102");
    assertEquals("CS102", module.getCode(), "Module code should be updated to CS102.");
  }

  /**
   * Tests that the module name can be set and retrieved correctly.
   */
  @Test
  @DisplayName("Test getting and setting module name")
  void testModuleName() {
    assertEquals("Intro to CS", module.getName(), "Module name should be 'Intro to CS'.");
    module.setName("Advanced CS");
    assertEquals("Advanced CS", module.getName(), "Module name should be updated to 'Advanced CS'.");
  }

  /**
   * Tests that the MNC flag can be set and retrieved correctly.
   */
  @Test
  @DisplayName("Test getting and setting module MNC flag")
  void testModuleMNC() {
    assertTrue(module.isMnc(), "MNC should be true initially.");
    module.setMnc(false);
    assertFalse(module.isMnc(), "MNC should be set to false.");
  }

  /**
   * Tests that grades can be added to the module and retrieved correctly.
   */
  @Test
  @DisplayName("Test adding grades to module")
  void testAddingGrades() {
    Grade grade1 = new Grade(85);
    Grade grade2 = new Grade(90);
    module.getGrades().add(grade1);
    module.getGrades().add(grade2);
    assertEquals(2, module.getGrades().size(), "Module should contain two grades.");
    assertEquals(85, module.getGrades().get(0).score, "First grade should be 85.");
    assertEquals(90, module.getGrades().get(1).score, "Second grade should be 90.");
  }

  /**
   * Tests setting the entire list of grades and verifying the contents.
   */
  @Test
  @DisplayName("Test setting the list of grades")
  void testSettingGrades() {
    Grade grade1 = new Grade(75);
    Grade grade2 = new Grade(95);
    module.setGrades(List.of(grade1, grade2));
    assertEquals(2, module.getGrades().size(), "Grades list should contain two grades.");
    assertEquals(75, module.getGrades().get(0).score, "First grade should be 75.");
    assertEquals(95, module.getGrades().get(1).score, "Second grade should be 95.");
  }
}

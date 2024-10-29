package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test class for the Grade model. Validates constructor and direct score access.
 * 
 * @version 0.1
 * @since 2024-10-29
 */
class GradeTest {

  /**
   * Tests that the Grade constructor correctly initializes the score field.
   */
  @Test
  @DisplayName("Test Grade constructor sets score correctly")
  void testGradeConstructor() {
    Grade grade = new Grade(85);
    assertEquals(85, grade.score, "Grade score should be set to 85.");
  }

  /**
   * Tests that the score can be updated directly, as the field is public.
   */
  @Test
  @DisplayName("Test changing the score directly")
  void testSetScoreDirectly() {
    Grade grade = new Grade(70);
    grade.score = 90;
    assertEquals(90, grade.score, "Grade score should be updated to 90.");
  }
}

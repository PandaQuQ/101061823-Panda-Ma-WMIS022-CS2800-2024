package uk.ac.rhul.cs2800.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test class for NoGradeAvailableException. Verifies that the exception is thrown
 * correctly with the expected message.
 * 
 * @version 0.1
 * @since 2024-10-29
 */
class NoGradeAvailableExceptionTest {

  /**
   * Tests that NoGradeAvailableException is thrown with the correct message.
   */
  @Test
  @DisplayName("Test NoGradeAvailableException message")
  void testExceptionMessage() {
    Exception exception = assertThrows(NoGradeAvailableException.class, () -> {
      throw new NoGradeAvailableException("No grades available for this module.");
    });
    assertEquals("No grades available for this module.", exception.getMessage(),
        "Exception message should match the provided message.");
  }
}

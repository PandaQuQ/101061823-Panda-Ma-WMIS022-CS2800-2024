package uk.ac.rhul.cs2800.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test class for NoRegistrationException. Verifies that the exception is thrown
 * correctly with the expected message.
 * 
 * @version 0.1
 * @since 2024-10-29
 */
class NoRegistrationExceptionTest {

  /**
   * Tests that NoRegistrationException is thrown with the correct message.
   */
  @Test
  @DisplayName("Test NoRegistrationException message")
  void testExceptionMessage() {
    Exception exception = assertThrows(NoRegistrationException.class, () -> {
      throw new NoRegistrationException("Student is not registered for this module.");
    });
    assertEquals("Student is not registered for this module.", exception.getMessage(),
        "Exception message should match the provided message.");
  }
}

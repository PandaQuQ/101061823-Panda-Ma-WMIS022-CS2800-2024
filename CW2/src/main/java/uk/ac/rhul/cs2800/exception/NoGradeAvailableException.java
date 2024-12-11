package uk.ac.rhul.cs2800.exception;

/**
 * Exception thrown when no grade is available for a specific module or student.
 *
 * @version 0.1
 * @since 2024-10-29
 */
public class NoGradeAvailableException extends Exception {
  private static final long serialVersionUID = 2091285415704371529L;

  /**
   * Constructs a NoGradeAvailableException with the specified message.
   *
   * @param message The detail message explaining the exception.
   */
  public NoGradeAvailableException(String message) {
    super(message);
  }
}


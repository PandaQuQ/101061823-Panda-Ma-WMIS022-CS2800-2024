package uk.ac.rhul.cs2800.exception;

/**
 * Exception thrown when a student attempts to access a module for which they are not registered.
 *
 * @version 0.1
 * @since 2024-10-29
 */
public class NoRegistrationException extends Exception {
  private static final long serialVersionUID = 6503724288101118059L;

  /**
   * Constructs a NoRegistrationException with the specified message.
   *
   * @param message The detail message explaining the exception.
   */
  public NoRegistrationException(String message) {
    super(message);
  }
}
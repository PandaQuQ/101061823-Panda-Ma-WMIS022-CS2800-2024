package uk.ac.rhul.cs2800;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main class for the Spring Boot application.
 */
@SpringBootApplication
public class Cw2Application {

  /**
   * Private constructor to prevent instantiation.
   */
  private Cw2Application() {
    throw new UnsupportedOperationException();
  }

  /**
   * The main method which serves as the entry point for the Spring Boot application.
   *
   * @param args command-line arguments
   */
  public static void main(final String[] args) {
    SpringApplication.run(Cw2Application.class, args);
  }

}
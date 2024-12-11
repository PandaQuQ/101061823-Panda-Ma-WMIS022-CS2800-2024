package uk.ac.rhul.cs2800;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

/**
 * The main class for the Spring Boot application.
 */
@SpringBootApplication
@EntityScan("uk.ac.rhul.cs2800.model")
public class Cw2Application {

  /**
   * The main method which serves as the entry point
   * for the Spring Boot application.
   *
   * @param args command-line arguments
   */
  public static void main(final String[] args) {
    SpringApplication.run(Cw2Application.class, args);
  }
}

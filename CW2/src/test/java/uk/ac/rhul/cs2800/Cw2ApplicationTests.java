package uk.ac.rhul.cs2800;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Test class for Cw2Application.
 *
 * @version 0.1
 * @since 2024-10-29
 */

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class Cw2ApplicationTests {

  /**
   * Test to verify that the Spring Boot application context loads successfully.
   */
  @Test
  void contextLoads() {
    // This test will pass if the application context loads successfully.
    // No additional assertions are needed.
  }

  /**
   * Test the main method to ensure the application starts without exceptions.
   */
  @Test
  void mainMethodTest() {
    Cw2Application.main(new String[] {});
    // If no exceptions are thrown, the test will pass.
  }
}

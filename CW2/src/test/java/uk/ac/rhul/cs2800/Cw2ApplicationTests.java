package uk.ac.rhul.cs2800;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.TestPropertySource;

/**
 * Test class for Cw2Application.
 *
 * @version 0.2
 * @since 2024-11-18
 */

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT) // Use a random port(not useful in this case)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@TestPropertySource(properties = "server.port=0") // Use a random port(not useful in this case)
public class Cw2ApplicationTests {

  @BeforeEach
  public void setUp() {
    System.setProperty("server.port", "0"); // Use a random port(the only useful one in this case)
  }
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

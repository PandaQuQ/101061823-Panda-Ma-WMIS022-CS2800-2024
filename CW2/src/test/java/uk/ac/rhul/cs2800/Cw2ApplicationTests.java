package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Test class for Cw2Application.
 */
@SpringBootTest(classes = ApplicationConfig.class)
class Cw2ApplicationTests {

  /**
   * Test to ensure the application context loads successfully.
   */
  @Test
  void contextLoads() {
    // This test will pass if the application context loads successfully
  }

  /**
   * Test to verify that the private constructor throws UnsupportedOperationException.
   * @throws Exception if reflection fails
   */
  @Test
  void testPrivateConstructor() throws Exception {
    Constructor<Cw2Application> constructor = Cw2Application.class.getDeclaredConstructor();
    constructor.setAccessible(true);

    InvocationTargetException exception = assertThrows(InvocationTargetException.class, () -> {
      constructor.newInstance();
    });

    assertTrue(exception.getCause() instanceof UnsupportedOperationException,
            "Expected UnsupportedOperationException to be thrown");
  }
}

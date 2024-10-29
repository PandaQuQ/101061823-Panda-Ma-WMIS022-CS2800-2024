package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Putting the Grade class under the microscope.
 *
 * @version 0.3
 * @since 2024-10-29
 */
public class GradeTest {

  private Grade grade;
  private Module module;

  /**
   * Setting up our test scenario.
   */
  @BeforeEach
  public void setUp() {
    // Initialize our test objects
    module = new Module("CS101", "Introduction to Computer Science", true);
    grade = new Grade(85, module);
  }

  /**
   * Test 1: Checking the constructor and getters.
   */
  @Test
  public void testConstructorAndGetters() {
    // Test 1
    assertEquals(85, grade.getScore());
    assertEquals(module, grade.getModule());
  }

  /**
   * Test 2: Changing the score.
   */
  @Test
  public void testSetScore() {
    // Test 2
    grade.setScore(90);
    assertEquals(90, grade.getScore());
  }

  /**
   * Test 3: Switching the module.
   */
  @Test
  public void testSetModule() {
    // Test 3
    Module newModule = new Module("CS102", "Data Structures", false);
    grade.setModule(newModule);
    assertEquals(newModule, grade.getModule());
  }

  /**
   * Test 4: Creating a grade with a negative score.(HAHA)
   */
  @Test
  public void testNegativeScore() {
    // Test 4
    Grade negativeGrade = new Grade(-10, module);
    assertEquals(-10, negativeGrade.getScore());
  }

  /**
   * Test 5: Setting the score to zero.
   */
  @Test
  public void testZeroScore() {
    // Test 5
    grade.setScore(0);
    assertEquals(0, grade.getScore());
  }

  /**
   * Test 6: Setting the module to null.
   */
  @Test
  public void testSetModuleToNull() {
    // Test 6
    grade.setModule(null);
    assertNull(grade.getModule());
  }

  /**
   * Test 7: Constructing a grade with a null module.
   */
  @Test
  public void testConstructorWithNullModule() {
    // Test 7
    Grade nullModuleGrade = new Grade(75, null);
    assertNull(nullModuleGrade.getModule());
    assertEquals(75, nullModuleGrade.getScore());
  }

  /**
   * Test 8: Checking equality of two grades with the same values.
   */
  @Test
  public void testGradeEquality() {
    // Test 8
    Grade anotherGrade = new Grade(85, module);
    assertNotSame(grade, anotherGrade);
    assertEquals(grade.getScore(), anotherGrade.getScore());
    assertEquals(grade.getModule(), anotherGrade.getModule());
  }

  /**
   * Test 9: Changing both score and module.
   */
  @Test
  public void testSetScoreAndModule() {
    // Test 9
    grade.setScore(95);
    Module newModule = new Module("CS103", "Algorithms", true);
    grade.setModule(newModule);

    assertEquals(95, grade.getScore());
    assertEquals(newModule, grade.getModule());
  }

  /**
   * Test 10: Creating a grade with the maximum integer score.
   */
  @Test
  public void testMaximumScore() {
    // Test 10
    Grade maxGrade = new Grade(Integer.MAX_VALUE, module);
    assertEquals(Integer.MAX_VALUE, maxGrade.getScore());
  }

  /**
   * Test 11: Creating a grade with the minimum integer score.
   */
  @Test
  public void testMinimumScore() {
    // Test 11
    Grade minGrade = new Grade(Integer.MIN_VALUE, module);
    assertEquals(Integer.MIN_VALUE, minGrade.getScore());
  }

  /**
   * Test 12: Setting a negative score after initialization.
   */
  @Test
  public void testSetNegativeScore() {
    // Test 12
    grade.setScore(-50);
    assertEquals(-50, grade.getScore());
  }

  /**
   * Test 13: Comparing grades with different modules.
   */
  @Test
  public void testMultipleGradesDifferentModules() {
    // Test 13
    Module module2 = new Module("CS104", "Operating Systems", false);
    Grade grade2 = new Grade(88, module2);

    assertNotEquals(grade.getModule(), grade2.getModule());
    assertNotEquals(grade.getScore(), grade2.getScore());
  }

  /**
   * Test 14: Changing the module after initialization.
   */
  @Test
  public void testSetModuleAfterInitialization() {
    // Test 14
    Module newModule = new Module("CS105", "Databases", true);
    grade.setModule(newModule);
    assertEquals(newModule, grade.getModule());
  }

  /**
   * Test 15: Creating a grade with a score of zero.
   */
  @Test
  public void testConstructorWithZeroScore() {
    // Test 15
    Grade zeroGrade = new Grade(0, module);
    assertEquals(0, zeroGrade.getScore());
    assertEquals(module, zeroGrade.getModule());
  }

  /**
   * Test 16: Changing the score multiple times.
   */
  @Test
  public void testChangeScoreMultipleTimes() {
    // Test 16
    grade.setScore(70);
    assertEquals(70, grade.getScore());
    grade.setScore(80);
    assertEquals(80, grade.getScore());
    grade.setScore(90);
    assertEquals(90, grade.getScore());
  }

  /**
   * Test 17: Changing the module multiple times.
   */
  @Test
  public void testChangeModuleMultipleTimes() {
    // Test 17
    Module moduleA = new Module("CS106", "Machine Learning", true);
    Module moduleB = new Module("CS107", "Artificial Intelligence", false);

    grade.setModule(moduleA);
    assertEquals(moduleA, grade.getModule());

    grade.setModule(moduleB);
    assertEquals(moduleB, grade.getModule());
  }

  /**
   * Test 18: Setting the same module again. No changes expected.
   */
  @Test
  public void testSetSameModule() {
    // Test 18
    grade.setModule(module);
    assertEquals(module, grade.getModule());
  }

  /**
   * Test 19: Changing the module shouldn't affect the score.
   */
  @Test
  public void testChangeModuleDoesNotAffectScore() {
    // Test 19
    Module newModule = new Module("CS108", "Networks", true);
    grade.setScore(85);
    grade.setModule(newModule);
    assertEquals(85, grade.getScore());
    assertEquals(newModule, grade.getModule());
  }

  /**
   * Test 20: Changing the score shouldn't affect the module.
   */
  @Test
  public void testChangeScoreDoesNotAffectModule() {
    // Test 20
    grade.setModule(module);
    grade.setScore(75);
    assertEquals(module, grade.getModule());
    assertEquals(75, grade.getScore());
  }
}

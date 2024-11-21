package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Grade class.
 *
 * @version 0.4
 * @since 2024-10-29
 */
public class GradeTest {

  private Grade grade;
  private Module module;
  private Student student;

  /**
   * Sets up the test environment.
   */
  @BeforeEach
  public void setUp() {
    module = new Module("CS101", "Introduction to Computer Science", true);
    student = new Student(1L, "John", "Doe", "johndoe", "john.doe@example.com");
    grade = new Grade(85, student, module);
  }

  /**
   * Tests the constructor and getters.
   */
  @Test
  public void testConstructorAndGetters() {
    assertEquals(85, grade.getScore(), "Score should be 85");
    assertEquals(module, grade.getModule(), "Module should match the provided module");
    assertEquals(student, grade.getStudent(), "Student should match the provided student");
  }

  /**
   * Tests changing the score.
   */
  @Test
  public void testSetScore() {
    grade.setScore(90);
    assertEquals(90, grade.getScore(), "Score should be updated to 90");
  }

  /**
   * Tests changing the module.
   */
  @Test
  public void testSetModule() {
    Module newModule = new Module("CS102", "Data Structures", false);
    grade.setModule(newModule);
    assertEquals(newModule, grade.getModule(), "Module should be updated to the new module");
  }

  /**
   * Tests changing the student.
   */
  @Test
  public void testSetStudent() {
    Student newStudent = new Student(2L, "Jane", "Smith", "janesmith", "jane.smith@example.com");
    grade.setStudent(newStudent);
    assertEquals(newStudent, grade.getStudent(), "Student should be updated to the new student");
  }

  /**
   * Tests setting the student to null.
   */
  @Test
  public void testSetStudentToNull() {
    grade.setStudent(null);
    assertNull(grade.getStudent(), "Student should be set to null");
  }

  /**
   * Verifies that changing the score does not affect the student or module.
   */
  @Test
  public void testChangeScoreDoesNotAffectStudentOrModule() {
    grade.setScore(75);
    assertEquals(module, grade.getModule(), "Module should remain unchanged");
    assertEquals(student, grade.getStudent(), "Student should remain unchanged");
    assertEquals(75, grade.getScore(), "Score should be updated to 75");
  }

  /**
   * Verifies that changing the module does not affect the student or score.
   */
  @Test
  public void testChangeModuleDoesNotAffectStudentOrScore() {
    Module newModule = new Module("CS103", "Algorithms", true);
    grade.setModule(newModule);
    assertEquals(student, grade.getStudent(), "Student should remain unchanged");
    assertEquals(85, grade.getScore(), "Score should remain unchanged");
    assertEquals(newModule, grade.getModule(), "Module should be updated to the new module");
  }

  /**
   * Tests equality between grades with the same values.
   */
  @Test
  public void testGradeEquality() {
    Grade anotherGrade = new Grade(85, student, module);
    assertNotSame(grade, anotherGrade, "Grades should be different instances");
    assertTrue(grade.equals(anotherGrade), "Grades should be equal");
  }

  /**
   * Tests creating a grade with null student and module.
   */
  @Test
  public void testConstructorWithNullValues() {
    Grade nullGrade = new Grade(75, null, null);
    assertNull(nullGrade.getStudent(), "Student should be null");
    assertNull(nullGrade.getModule(), "Module should be null");
    assertEquals(75, nullGrade.getScore(), "Score should be 75");
  }

  /**
   * Tests setting the score to a negative value.
   */
  @Test
  public void testSetNegativeScore() {
    try {
      grade.setScore(-10);
      fail("Setting a negative score should throw an exception");
    } catch (IllegalArgumentException e) {
      assertEquals("Score must be between 0 and 100", e.getMessage());
    }
  }

  /**
   * Tests setting the score above 100.
   */
  @Test
  public void testSetScoreAboveMax() {
    try {
      grade.setScore(110);
      fail("Setting a score above 100 should throw an exception");
    } catch (IllegalArgumentException e) {
      assertEquals("Score must be between 0 and 100", e.getMessage());
    }
  }

  /**
   * Tests the hashCode method.
   */
  @Test
  public void testHashCode() {
    Grade anotherGrade = new Grade(85, student, module);
    assertEquals(grade.hashCode(), anotherGrade.hashCode(), "Hash codes should be equal for equal grades");
  }

  /**
   * Tests the toString method.
   */
  @Test
  public void testToString() {
    String expected = "Grade{score=85, student=Student{id=1, firstName='John', lastName='Doe', username='johndoe', email='john.doe@example.com'}, module=Module{code='CS101', name='Introduction to Computer Science', mandatoryNonCondonable=true}}";
    assertEquals(expected, grade.toString(), "toString output should match the expected format");
  }
}

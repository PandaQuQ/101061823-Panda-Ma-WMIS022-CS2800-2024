package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * Tests for the Student class.
 *
 * @version 0.4
 * @since 2024-10-29
 */
public class StudentTest {

  private Student student;
  private Module module1;
  private Module module2;
  private Grade grade1;
  private Grade grade2;

  /**
   * Set up the test environment.
   */
  @BeforeEach
  public void setUp() {
    student = new Student(1L, "John", "Doe", "jd123", "john.doe@example.com");
    module1 = new Module("CS101", "Introduction to Computer Science", true);
    module2 = new Module("CS102", "Data Structures", false);
    grade1 = new Grade(85, student, module1);
    grade2 = new Grade(90, student, module2);
  }

  /**
   * Test the constructor and getters.
   */
  @Test
  public void testConstructorAndGetters() {
    assertEquals(1L, student.getId());
    assertEquals("John", student.getFirstName());
    assertEquals("Doe", student.getLastName());
    assertEquals("jd123", student.getUsername());
    assertEquals("john.doe@example.com", student.getEmail());
  }

  /**
   * Test setting and getting various fields.
   */
  @Test
  public void testSetters() {
    student.setId(2L);
    student.setFirstName("Jane");
    student.setLastName("Smith");
    student.setUsername("js456");
    student.setEmail("jane.smith@example.com");

    assertEquals(2L, student.getId());
    assertEquals("Jane", student.getFirstName());
    assertEquals("Smith", student.getLastName());
    assertEquals("js456", student.getUsername());
    assertEquals("jane.smith@example.com", student.getEmail());
  }

  /**
   * Test registering for a module.
   */
  @Test
  public void testRegisterModule() throws NoRegistrationException {
    student.registerModule(module1);
    assertEquals(1, student.getRegistrations().size());
    assertEquals(module1, student.getRegistrations().get(0).getModule());
  }

  /**
   * Test registering for the same module twice.
   */
  @Test
  public void testRegisterModuleDuplicate() {
    assertThrows(NoRegistrationException.class, () -> {
      student.registerModule(module1);
      student.registerModule(module1);
    });
  }

  /**
   * Test adding a grade.
   */
  @Test
  public void testAddGrade() throws NoRegistrationException {
    student.addGrade(grade1);
    assertEquals(1, student.getGrades().size());
    assertEquals(grade1, student.getGrades().get(0));
  }

  /**
   * Test computing average without grades.
   */
  @Test
  public void testComputeAverageNoGrades() {
    assertThrows(NoGradeAvailableException.class, student::computeAverage);
  }

  /**
   * Test computing average with grades.
   */
  @Test
  public void testComputeAverage() throws NoGradeAvailableException, NoRegistrationException {
    student.addGrade(grade1);
    student.addGrade(grade2);
    float average = student.computeAverage();
    assertEquals(87.5f, average);
  }

  /**
   * Test getting a grade for a specific module.
   */
  @Test
  public void testGetGrade() throws NoGradeAvailableException, NoRegistrationException {
    student.addGrade(grade1);
    Grade retrievedGrade = student.getGrade(module1);
    assertEquals(grade1, retrievedGrade);
  }

  /**
   * Test getting a grade for a module without any grades.
   */
  @Test
  public void testGetGradeNoGrade() {
    assertThrows(NoGradeAvailableException.class, () -> student.getGrade(module1));
  }

  /**
   * Test retrieving all grades.
   */
  @Test
  public void testGetGrades() throws NoRegistrationException {
    student.addGrade(grade1);
    student.addGrade(grade2);
    assertEquals(2, student.getGrades().size());
    assertTrue(student.getGrades().contains(grade1));
    assertTrue(student.getGrades().contains(grade2));
  }

  /**
   * Test registering for multiple modules.
   */
  @Test
  public void testRegisterMultipleModules() throws NoRegistrationException {
    student.registerModule(module1);
    student.registerModule(module2);
    assertEquals(2, student.getRegistrations().size());
  }

  /**
   * Test computing average with grades of zero.
   */
  @Test
  public void testComputeAverageZeroGrades() throws NoGradeAvailableException, NoRegistrationException {
    student.addGrade(new Grade(0, student, module1));
    float average = student.computeAverage();
    assertEquals(0.0f, average);
  }

  /**
   * Test adding a grade with a negative score.
   */
  @Test
  public void testAddGradeNegativeScore() throws NoRegistrationException {
    Grade negativeGrade = new Grade(-10, student, module1);
    student.addGrade(negativeGrade);
    assertEquals(-10, student.getGrades().get(0).getScore());
  }

  /**
   * Test changing the student's ID.
   */
  @Test
  public void testSetAndGetId() {
    student.setId(5L);
    assertEquals(5L, student.getId());
  }

  /**
   * Test updating the email.
   */
  @Test
  public void testSetAndGetEmail() {
    student.setEmail("new.email@example.com");
    assertEquals("new.email@example.com", student.getEmail());
  }
}

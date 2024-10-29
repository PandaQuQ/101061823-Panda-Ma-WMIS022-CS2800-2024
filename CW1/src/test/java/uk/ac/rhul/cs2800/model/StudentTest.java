package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * Testing the Student class because we need to make sure it actually works.
 *
 * @version 0.3
 * @since 2024-10-29
 */
public class StudentTest {

  private Student student;
  private Module module1;
  private Module module2;
  private Grade grade1;
  private Grade grade2;

  /**
   * Setting up our test subjects. 
   */
  @BeforeEach
  public void setUp() {
    // Initialize some students and modules
    student = new Student(1L, "John", "Doe", "jd123", "john.doe@example.com");
    module1 = new Module("CS101", "Introduction to Computer Science", true);
    module2 = new Module("CS102", "Data Structures", false);
    grade1 = new Grade(85, module1);
    grade2 = new Grade(90, module2);
  }

  /**
   * Test 1: Making sure the constructor and getters are doing their job.
   */
  @Test
  public void testConstructorAndGetters() {
    // Test 1
    assertEquals(1L, student.getId());
    assertEquals("John", student.getFirstName());
    assertEquals("Doe", student.getLastName());
    assertEquals("jd123", student.getUsername());
    assertEquals("john.doe@example.com", student.getEmail());
  }

  /**
   * Test 2: Change some things up with the setters.
   */
  @Test
  public void testSetters() {
    // Test 2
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
   * Test 3: Register for a module.
   */
  @Test
  public void testRegisterModule() throws NoRegistrationException {
    // Test 3
    student.registerModule(module1);
    assertEquals(1, student.getRegistrations().size());
    assertEquals(module1, student.getRegistrations().get(0).getModule());
  }

  /**
   * Test 4: NoDuplicate
   */
  @Test
  public void testRegisterModuleDuplicate() {
    // Test 4
    assertThrows(NoRegistrationException.class, () -> {
      student.registerModule(module1);
      student.registerModule(module1);
    });
  }

  /**
   * Test 5: AddGrade test
   */
  @Test
  public void testAddGrade() {
    // Test 5
    student.addGrade(grade1);
    assertEquals(1, student.getGrades().size());
    assertEquals(grade1, student.getGrades().get(0));
  }

  /**
   * Test 6: Compute average without grades. Shouldn't work!
   */
  @Test
  public void testComputeAverageNoGrades() {
    // Test 6
    assertThrows(NoGradeAvailableException.class, () -> {
      student.computeAverage();
    });
  }

  /**
   * Test 7: Compute average with grades.
   */
  @Test
  public void testComputeAverage() throws NoGradeAvailableException {
    // Test 7
    student.addGrade(grade1);
    student.addGrade(grade2);
    float average = student.computeAverage();
    assertEquals(87.5f, average);
  }

  /**
   * Test 8: Getting a grade for a specific module.
   */
  @Test
  public void testGetGrade() throws NoGradeAvailableException {
    // Test 8
    student.addGrade(grade1);
    Grade retrievedGrade = student.getGrade(module1);
    assertEquals(grade1, retrievedGrade);
  }

  /**
   * Test 9: Trying to get a grade for a module without grades.
   */
  @Test
  public void testGetGradeNoGrade() {
    // Test 9
    assertThrows(NoGradeAvailableException.class, () -> {
      student.getGrade(module1);
    });
  }

  /**
   * Test 10: Checking out all the grades.
   */
  @Test
  public void testGetGrades() {
    // Test 10
    student.addGrade(grade1);
    student.addGrade(grade2);
    assertEquals(2, student.getGrades().size());
    assertTrue(student.getGrades().contains(grade1));
    assertTrue(student.getGrades().contains(grade2));
  }

  /**
   * Test 11: Looking at the registered modules.
   */
  @Test
  public void testGetRegistrations() throws NoRegistrationException {
    // Test 11
    student.registerModule(module1);
    student.registerModule(module2);
    assertEquals(2, student.getRegistrations().size());
    assertEquals(module1, student.getRegistrations().get(0).getModule());
    assertEquals(module2, student.getRegistrations().get(1).getModule());
  }

  /**
   * Test 12: Grades setter (hope I can get this in real life XD)
   */
  @Test
  public void testSetGrades() {
    // Test 12
    student.getGrades().add(grade1);
    assertEquals(1, student.getGrades().size());
  }

  /**
   * Test 13: Directly adding registrations.
   */
  @Test
  public void testSetRegistrations() throws NoRegistrationException {
    // Test 13
    student.registerModule(module1);
    assertEquals(1, student.getRegistrations().size());
  }

  /**
   * Test 14: Adding more grades and computing average.
   */
  @Test
  public void testComputeAverageMultipleGrades() throws NoGradeAvailableException {
    // Test 14
    student.addGrade(grade1);
    student.addGrade(new Grade(75, module1));
    student.addGrade(grade2);
    float average = student.computeAverage();
    assertEquals(83.333336f, average);
  }

  /**
   * Test 15: Getting a grade when there are multiple grades. Should be the latest one
   */
  @Test
  public void testGetGradeMultipleGrades() throws NoGradeAvailableException {
    // Test 15
    student.addGrade(grade1);
    student.addGrade(new Grade(75, module1));
    Grade retrievedGrade = student.getGrade(module1);
    assertEquals(grade1, retrievedGrade);
  }

  /**
   * Test 16: Registering for multiple modules. 
   */
  @Test
  public void testRegisterMultipleModules() throws NoRegistrationException {
    // Test 16
    student.registerModule(module1);
    student.registerModule(module2);
    assertEquals(2, student.getRegistrations().size());
  }

  /**
   * Test 17: Computing average with grades of zero.
   */
  @Test
  public void testComputeAverageZeroGrades() throws NoGradeAvailableException {
    // Test 17
    student.addGrade(new Grade(0, module1));
    float average = student.computeAverage();
    assertEquals(0.0f, average);
  }

  /**
   * Test 18: Adding a grade with negative score. How bruh?
   */
  @Test
  public void testAddGradeNegativeScore() {
    // Test 18
    Grade negativeGrade = new Grade(-10, module1);
    student.addGrade(negativeGrade);
    assertEquals(-10, student.getGrades().get(0).getScore());
  }

  /**
   * Test 19: Changing the student's ID. Very weird but might happen.
   */
  @Test
  public void testSetAndGetId() {
    // Test 19
    student.setId(5L);
    assertEquals(5L, student.getId());
  }

  /**
   * Test 20: Updating the email. (yeah I need this deffo)
   */
  @Test
  public void testSetAndGetEmail() {
    // Test 20
    student.setEmail("new.email@example.com");
    assertEquals("new.email@example.com", student.getEmail());
  }
}

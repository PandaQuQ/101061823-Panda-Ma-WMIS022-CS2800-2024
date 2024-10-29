package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Putting the Registration class through its paces. Let's see if registrations are handled properly!
 *
 * @version 0.3
 * @since 2024-10-29
 */
public class RegistrationTest {

  private Registration registration;
  private Student student;
  private Module module;

  /**
   * Setting up our test subjects.
   */
  @BeforeEach
  public void setUp() {
    // Initialize our test objects
    student = new Student(1L, "John", "Doe", "jd123", "john.doe@example.com");
    module = new Module("CS101", "Introduction to Computer Science", true);
    registration = new Registration(student, module);
  }

  /**
   * Test 1: Checking the constructor and getters.
   */
  @Test
  public void testConstructorAndGetters() {
    // Test 1
    assertEquals(student, registration.getStudent());
    assertEquals(module, registration.getModule());
  }

  /**
   * Test 2: Changing the student in the registration.
   */
  @Test
  public void testSetStudent() {
    // Test 2
    Student newStudent = new Student(2L, "Jane", "Smith", "js456", "jane.smith@example.com");
    registration.setStudent(newStudent);
    assertEquals(newStudent, registration.getStudent());
  }

  /**
   * Test 3: Changing the module in the registration.
   */
  @Test
  public void testSetModule() {
    // Test 3
    Module newModule = new Module("CS102", "Data Structures", false);
    registration.setModule(newModule);
    assertEquals(newModule, registration.getModule());
  }

  /**
   * Test 4: Checking out the toString method.
   */
  @Test
  public void testToString() {
    // Test 4
    String expected = "Registration{student=" + student + ", module=" + module + '}';
    assertEquals(expected, registration.toString());
  }

  /**
   * Test 5: Comparing two identical registrations. Should be equal(hpflly)
   */
  @Test
  public void testEqualsSame() {
    // Test 5
    Registration sameRegistration = new Registration(student, module);
    assertEquals(registration, sameRegistration);
  }

  /**
   * Test 6: Comparing registrations with different students.
   */
  @Test
  public void testEqualsDifferentStudent() {
    // Test 6
    Student newStudent = new Student(2L, "Jane", "Smith", "js456", "jane.smith@example.com");
    Registration differentRegistration = new Registration(newStudent, module);
    assertNotEquals(registration, differentRegistration);
  }

  /**
   * Test 7: Comparing registrations with different modules. Deffo different.
   */
  @Test
  public void testEqualsDifferentModule() {
    // Test 7
    Module newModule = new Module("CS102", "Data Structures", false);
    Registration differentRegistration = new Registration(student, newModule);
    assertNotEquals(registration, differentRegistration);
  }

  /**
   * Test 8: Checking hash code consistency. (Dunno why I need this but for passing Jacoco it's fine)
   */
  @Test
  public void testHashCodeConsistency() {
    // Test 8
    Registration sameRegistration = new Registration(student, module);
    assertEquals(registration.hashCode(), sameRegistration.hashCode());
  }

  /**
   * Test 9: Comparing with null. Should not be equal.
   */
  @Test
  public void testEqualsNull() {
    // Test 9
    assertNotEquals(registration, null);
  }

  /**
   * Test 10: Comparing with a different type of object.
   */
  @Test
  public void testEqualsDifferentObject() {
    // Test 10
    assertNotEquals(registration, "Just a string");
  }

  /**
   * Test 11: Setting student to null. (Really?)
   */
  @Test
  public void testSetStudentNull() {
    // Test 11
    registration.setStudent(null);
    assertNull(registration.getStudent());
  }

  /**
   * Test 12: Setting module to null. (...)
   */
  @Test
  public void testSetModuleNull() {
    // Test 12
    registration.setModule(null);
    assertNull(registration.getModule());
  }

  /**
   * Test 13: Creating a registration with null student. 
   */
  @Test
  public void testConstructorNullStudent() {
    // Test 13
    Registration nullStudentRegistration = new Registration(null, module);
    assertNull(nullStudentRegistration.getStudent());
    assertEquals(module, nullStudentRegistration.getModule());
  }

  /**
   * Test 14: Creating a registration with null module. 
   */
  @Test
  public void testConstructorNullModule() {
    // Test 14
    Registration nullModuleRegistration = new Registration(student, null);
    assertEquals(student, nullModuleRegistration.getStudent());
    assertNull(nullModuleRegistration.getModule());
  }

  /**
   * Test 15: Comparing registrations where both student and module are null. 
   */
  @Test
  public void testEqualsBothNull() {
    // Test 15
    Registration registrationA = new Registration(null, null);
    Registration registrationB = new Registration(null, null);
    assertEquals(registrationA, registrationB);
  }

  /**
   * Test 16: Checking hash code when fields are null. Should handle gracefully.
   */
  @Test
  public void testHashCodeNullFields() {
    // Test 16
    Registration nullFieldsRegistration = new Registration(null, null);
    assertEquals(0, nullFieldsRegistration.hashCode());
  }

  /**
   * Test 17: Checking toString when fields are null.
   */
  @Test
  public void testToStringNullFields() {
    // Test 17
    registration.setStudent(null);
    registration.setModule(null);
    String expected = "Registration{student=null, module=null}";
    assertEquals(expected, registration.toString());
  }

  /**
   * Test 18: Changing both student and module after creation.
   */
  @Test
  public void testChangeBothFields() {
    // Test 18
    Student newStudent = new Student(3L, "Alice", "Brown", "ab789", "alice.brown@example.com");
    Module newModule = new Module("CS103", "Algorithms", true);
    registration.setStudent(newStudent);
    registration.setModule(newModule);

    assertEquals(newStudent, registration.getStudent());
    assertEquals(newModule, registration.getModule());
  }

  /**
   * Test 19: Comparing registrations with same student but different module.
   */
  @Test
  public void testEqualsSameStudentDifferentModule() {
    // Test 19
    Module newModule = new Module("CS104", "Operating Systems", false);
    Registration differentRegistration = new Registration(student, newModule);
    assertNotEquals(registration, differentRegistration);
  }

  /**
   * Test 20: Comparing registrations with different student but same module.
   */
  @Test
  public void testEqualsDifferentStudentSameModule() {
    // Test 20
    Student newStudent = new Student(4L, "Bob", "Green", "bg012", "bob.green@example.com");
    Registration differentRegistration = new Registration(newStudent, module);
    assertNotEquals(registration, differentRegistration);
  }
}

package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Registration class.
 *
 * @version 0.4
 * @since 2024-10-29
 */
public class RegistrationTest {

  private Registration registration;
  private Student student;
  private Module module;

  /**
   * Sets up the test environment.
   */
  @BeforeEach
  public void setUp() {
    // Initialize our test objects
    student = new Student(1L, "John", "Doe", "jd123", "john.doe@example.com");
    module = new Module("CS101", "Introduction to Computer Science", true);
    registration = new Registration(student, module);
  }

  /**
   * Tests the constructor and getters.
   */
  @Test
  public void testConstructorAndGetters() {
    assertEquals(student, registration.getStudent(), "Student should match the provided student");
    assertEquals(module, registration.getModule(), "Module should match the provided module");
  }

  /**
   * Tests setting the student.
   */
  @Test
  public void testSetStudent() {
    Student newStudent = new Student(2L, "Jane", "Smith", "js456", "jane.smith@example.com");
    registration.setStudent(newStudent);
    assertEquals(newStudent, registration.getStudent(), "Student should be updated to the new student");
  }

  /**
   * Tests setting the module.
   */
  @Test
  public void testSetModule() {
    Module newModule = new Module("CS102", "Data Structures", false);
    registration.setModule(newModule);
    assertEquals(newModule, registration.getModule(), "Module should be updated to the new module");
  }

  /**
   * Tests the toString method.
   */
  @Test
  public void testToString() {
    String expected = "Registration{student=" + student + ", module=" + module + '}';
    assertEquals(expected, registration.toString(), "toString output should match the expected format");
  }

  /**
   * Tests equality between identical registrations.
   */
  @Test
  public void testEqualsSame() {
    Registration sameRegistration = new Registration(student, module);
    assertEquals(registration, sameRegistration, "Registrations with the same student and module should be equal");
  }

  /**
   * Tests equality between registrations with different students.
   */
  @Test
  public void testEqualsDifferentStudent() {
    Student newStudent = new Student(2L, "Jane", "Smith", "js456", "jane.smith@example.com");
    Registration differentRegistration = new Registration(newStudent, module);
    assertNotEquals(registration, differentRegistration, "Registrations with different students should not be equal");
  }

  /**
   * Tests equality between registrations with different modules.
   */
  @Test
  public void testEqualsDifferentModule() {
    Module newModule = new Module("CS102", "Data Structures", false);
    Registration differentRegistration = new Registration(student, newModule);
    assertNotEquals(registration, differentRegistration, "Registrations with different modules should not be equal");
  }

  /**
   * Tests hash code consistency.
   */
  @Test
  public void testHashCodeConsistency() {
    Registration sameRegistration = new Registration(student, module);
    assertEquals(registration.hashCode(), sameRegistration.hashCode(), "Hash codes should be equal for equal registrations");
  }

  /**
   * Tests comparing with null.
   */
  @Test
  public void testEqualsNull() {
    assertNotEquals(registration, null, "Registration should not be equal to null");
  }

  /**
   * Tests comparing with a different type.
   */
  @Test
  public void testEqualsDifferentObject() {
    assertNotEquals(registration, "Just a string", "Registration should not be equal to a different type");
  }

  /**
   * Tests setting the student to null.
   */
  @Test
  public void testSetStudentNull() {
    registration.setStudent(null);
    assertNull(registration.getStudent(), "Student should be set to null");
  }

  /**
   * Tests setting the module to null.
   */
  @Test
  public void testSetModuleNull() {
    registration.setModule(null);
    assertNull(registration.getModule(), "Module should be set to null");
  }

  /**
   * Tests creating a registration with a null student.
   */
  @Test
  public void testConstructorNullStudent() {
    Registration nullStudentRegistration = new Registration(null, module);
    assertNull(nullStudentRegistration.getStudent(), "Student should be null");
    assertEquals(module, nullStudentRegistration.getModule(), "Module should match the provided module");
  }

  /**
   * Tests creating a registration with a null module.
   */
  @Test
  public void testConstructorNullModule() {
    Registration nullModuleRegistration = new Registration(student, null);
    assertEquals(student, nullModuleRegistration.getStudent(), "Student should match the provided student");
    assertNull(nullModuleRegistration.getModule(), "Module should be null");
  }

  /**
   * Tests equality when both student and module are null.
   */
  @Test
  public void testEqualsBothNull() {
    Registration registrationA = new Registration(null, null);
    Registration registrationB = new Registration(null, null);
    assertEquals(registrationA, registrationB, "Registrations with null student and module should be equal");
  }

  /**
   * Tests hash code when fields are null.
   */
  @Test
  public void testHashCodeNullFields() {
    Registration nullFieldsRegistration = new Registration(null, null);
    assertEquals(0, nullFieldsRegistration.hashCode(), "Hash code should be 0 when fields are null");
  }

  /**
   * Tests toString when fields are null.
   */
  @Test
  public void testToStringNullFields() {
    registration.setStudent(null);
    registration.setModule(null);
    String expected = "Registration{student=null, module=null}";
    assertEquals(expected, registration.toString(), "toString output should match the expected format when fields are null");
  }

  /**
   * Tests changing both student and module after creation.
   */
  @Test
  public void testChangeBothFields() {
    Student newStudent = new Student(3L, "Alice", "Brown", "ab789", "alice.brown@example.com");
    Module newModule = new Module("CS103", "Algorithms", true);
    registration.setStudent(newStudent);
    registration.setModule(newModule);
    assertEquals(newStudent, registration.getStudent(), "Student should be updated to the new student");
    assertEquals(newModule, registration.getModule(), "Module should be updated to the new module");
  }

  /**
   * Tests equality with same student but different module.
   */
  @Test
  public void testEqualsSameStudentDifferentModule() {
    Module newModule = new Module("CS104", "Operating Systems", false);
    Registration differentRegistration = new Registration(student, newModule);
    assertNotEquals(registration, differentRegistration, "Registrations with the same student but different modules should not be equal");
  }

  /**
   * Tests equality with different student but same module.
   */
  @Test
  public void testEqualsDifferentStudentSameModule() {
    Student newStudent = new Student(4L, "Bob", "Green", "bg012", "bob.green@example.com");
    Registration differentRegistration = new Registration(newStudent, module);
    assertNotEquals(registration, differentRegistration, "Registrations with different students but the same module should not be equal");
  }

  /**
   * Tests changing only the student after creation.
   */
  @Test
  public void testChangeOnlyStudent() {
    Student newStudent = new Student(5L, "Charlie", "White", "cw456", "charlie.white@example.com");
    registration.setStudent(newStudent);
    assertEquals(newStudent, registration.getStudent(), "Student should be updated to the new student");
    assertEquals(module, registration.getModule(), "Module should remain unchanged");
  }

  /**
   * Tests changing only the module after creation.
   */
  @Test
  public void testChangeOnlyModule() {
    Module newModule = new Module("CS107", "Machine Learning", true);
    registration.setModule(newModule);
    assertEquals(student, registration.getStudent(), "Student should remain unchanged");
    assertEquals(newModule, registration.getModule(), "Module should be updated to the new module");
  }

  /**
   * Tests the no-args constructor.
   */
  @Test
  public void testNoArgsConstructor() {
    Registration emptyRegistration = new Registration();
    assertNull(emptyRegistration.getStudent(), "Student should be null in no-args constructor");
    assertNull(emptyRegistration.getModule(), "Module should be null in no-args constructor");
    assertNull(emptyRegistration.getId(), "ID should be null in no-args constructor");
  }

  /**
   * Tests setting and getting the ID.
   */
  @Test
  public void testGetSetId() {
    Long id = 123L;
    registration.setId(id);
    assertEquals(id, registration.getId(), "ID should be set and retrieved correctly");
  }

  /**
   * Tests equality when student is null.
   */
  @Test
  public void testEqualsNullStudent() {
    Registration registrationA = new Registration(null, module);
    Registration registrationB = new Registration(null, module);
    assertEquals(registrationA, registrationB, "Registrations with null students but same module should be equal");
  }

  /**
   * Tests equality when module is null.
   */
  @Test
  public void testEqualsNullModule() {
    Registration registrationA = new Registration(student, null);
    Registration registrationB = new Registration(student, null);
    assertEquals(registrationA, registrationB, "Registrations with same student but null modules should be equal");
  }

  /**
   * Tests equality when one registration has null fields.
   */
  @Test
  public void testEqualsOneNullField() {
    Registration registrationA = new Registration(null, module);
    Registration registrationB = new Registration(student, module);
    assertNotEquals(registrationA, registrationB, "Registrations should not be equal when one has null student");

    registrationA = new Registration(student, null);
    registrationB = new Registration(student, module);
    assertNotEquals(registrationA, registrationB, "Registrations should not be equal when one has null module");
  }

  /**
   * Tests hash code when student is null.
   */
  @Test
  public void testHashCodeNullStudent() {
    Registration registrationA = new Registration(null, module);
    Registration registrationB = new Registration(null, module);
    assertEquals(registrationA.hashCode(), registrationB.hashCode(), "Hash codes should be equal when student is null");
  }

  /**
   * Tests hash code when module is null.
   */
  @Test
  public void testHashCodeNullModule() {
    Registration registrationA = new Registration(student, null);
    Registration registrationB = new Registration(student, null);
    assertEquals(registrationA.hashCode(), registrationB.hashCode(), "Hash codes should be equal when module is null");
  }

  /**
   * Tests toString when student is null.
   */
  @Test
  public void testToStringNullStudent() {
    registration.setStudent(null);
    String expected = "Registration{student=null, module=" + module + '}';
    assertEquals(expected, registration.toString(), "toString output should match expected format when student is null");
  }

  /**
   * Tests toString when module is null.
   */
  @Test
  public void testToStringNullModule() {
    registration.setModule(null);
    String expected = "Registration{student=" + student + ", module=null}";
    assertEquals(expected, registration.toString(), "toString output should match expected format when module is null");
  }
  /**
   * Tests setting and getting a null ID.
   */
  @Test
  public void testSetGetNullId() {
    registration.setId(null);
    assertNull(registration.getId(), "ID should be null after setting to null");
  }

  /**
   * Tests equality with the same object reference.
   */
  @Test
  public void testEqualsSameReference() {
    assertEquals(registration, registration, "A registration should be equal to itself");
  }

}

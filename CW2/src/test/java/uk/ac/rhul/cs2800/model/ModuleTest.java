package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Module class.
 *
 * @version 0.4
 * @since 2024-10-29
 */
public class ModuleTest {

  private Module module;

  /**
   * Sets up the test environment.
   */
  @BeforeEach
  public void setUp() {
    // Initialize our test module
    module = new Module("CS101", "Introduction to Computer Science", true);
  }

  /**
   * Tests the constructor and getters.
   */
  @Test
  public void testConstructorAndGetters() {
    assertEquals("CS101", module.getCode());
    assertEquals("Introduction to Computer Science", module.getName());
    assertTrue(module.isMnc(), "Module should be mandatory non-condonable");
  }

  /**
   * Tests setting the code.
   */
  @Test
  public void testSetCode() {
    module.setCode("CS102");
    assertEquals("CS102", module.getCode(), "Code should be updated to CS102");
  }

  /**
   * Tests setting the name.
   */
  @Test
  public void testSetName() {
    module.setName("Data Structures");
    assertEquals("Data Structures", module.getName(), "Name should be updated to Data Structures");
  }

  /**
   * Tests setting the mnc flag to false.
   */
  @Test
  public void testSetMncFalse() {
    module.setMnc(false);
    assertFalse(module.isMnc(), "Module should not be mandatory non-condonable");
  }

  /**
   * Tests setting the mnc flag to true.
   */
  @Test
  public void testSetMncTrue() {
    module.setMnc(false);
    module.setMnc(true);
    assertTrue(module.isMnc(), "Module should be mandatory non-condonable");
  }

  /**
   * Tests the toString method.
   */
  @Test
  public void testToString() {
    String expected = "Module{code='CS101', name='Introduction to Computer Science', mandatoryNonCondonable=true}";
    assertEquals(expected, module.toString(), "toString output should match the expected format");
  }

  /**
   * Tests equality between modules with the same code.
   */
  @Test
  public void testEqualsSameCode() {
    Module sameModule = new Module("CS101", "Different Name", false);
    assertEquals(module, sameModule, "Modules with the same code should be equal");
  }

  /**
   * Tests equality between modules with different codes.
   */
  @Test
  public void testEqualsDifferentCode() {
    Module differentModule = new Module("CS104", "Operating Systems", true);
    assertNotEquals(module, differentModule, "Modules with different codes should not be equal");
  }

  /**
   * Tests hashCode consistency with equals.
   */
  @Test
  public void testHashCodeConsistency() {
    Module sameModule = new Module("CS101", "Different Name", false);
    assertEquals(module.hashCode(), sameModule.hashCode(), "Hash codes should be equal for equal modules");
  }

  /**
   * Tests setting the code to null.
   */
  @Test
  public void testSetCodeNull() {
    module.setCode(null);
    assertNull(module.getCode(), "Code should be set to null");
  }

  /**
   * Tests setting the name to null.
   */
  @Test
  public void testSetNameNull() {
    module.setName(null);
    assertNull(module.getName(), "Name should be set to null");
  }

  /**
   * Tests creating a module with null code.
   */
  @Test
  public void testConstructorNullCode() {
    Module nullCodeModule = new Module(null, "Some Name", true);
    assertNull(nullCodeModule.getCode(), "Code should be null");
  }

  /**
   * Tests creating a module with null name.
   */
  @Test
  public void testConstructorNullName() {
    Module nullNameModule = new Module("CS105", null, false);
    assertNull(nullNameModule.getName(), "Name should be null");
  }

  /**
   * Tests comparing modules when both codes are null.
   */
  @Test
  public void testEqualsBothNullCodes() {
    Module moduleA = new Module(null, "Name A", true);
    Module moduleB = new Module(null, "Name B", false);
    assertEquals(moduleA, moduleB, "Modules with null codes should be equal");
  }

  /**
   * Tests hashCode when code is null.
   */
  @Test
  public void testHashCodeNullCode() {
    Module nullCodeModule = new Module(null, "Some Name", true);
    assertEquals(0, nullCodeModule.hashCode(), "Hash code should be 0 when code is null");
  }

  /**
   * Tests toString when fields are null.
   */
  @Test
  public void testToStringNullFields() {
    module.setCode(null);
    module.setName(null);
    String expected = "Module{code='null', name='null', mandatoryNonCondonable=true}";
    assertEquals(expected, module.toString(), "toString output should match the expected format when fields are null");
  }

  /**
   * Tests changing all fields after creation.
   */
  @Test
  public void testChangeAllFields() {
    module.setCode("CS106");
    module.setName("Databases");
    module.setMnc(false);
    assertEquals("CS106", module.getCode(), "Code should be updated to CS106");
    assertEquals("Databases", module.getName(), "Name should be updated to Databases");
    assertFalse(module.isMnc(), "Module should not be mandatory non-condonable");
  }

  /**
   * Tests comparing with null.
   */
  @Test
  public void testEqualsNull() {
    assertNotEquals(module, null, "Module should not be equal to null");
  }

  /**
   * Tests comparing with a different type.
   */
  @Test
  public void testEqualsDifferentObject() {
    assertNotEquals(module, "Just a string", "Module should not be equal to a different type");
  }
}

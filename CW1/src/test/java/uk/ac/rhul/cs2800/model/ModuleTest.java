package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Time to give the Module class a thorough check-up.
 *
 * @version 0.3
 * @since 2024-10-29
 */
public class ModuleTest {

  private Module module;

  /**
   * Setting up our test environment.
   */
  @BeforeEach
  public void setUp() {
    // Initialize our test module
    module = new Module("CS101", "Introduction to Computer Science", true);
  }

  /**
   * Test 1: Checking the constructor and getters.
   */
  @Test
  public void testConstructorAndGetters() {
    // Test 1
    assertEquals("CS101", module.getCode());
    assertEquals("Introduction to Computer Science", module.getName());
    assertTrue(module.isMnc());
  }

  /**
   * Test 2: Changing the module code.
   */
  @Test
  public void testSetCode() {
    // Test 2
    module.setCode("CS102");
    assertEquals("CS102", module.getCode());
  }

  /**
   * Test 3: Updating the module name.
   */
  @Test
  public void testSetName() {
    // Test 3
    module.setName("Data Structures");
    assertEquals("Data Structures", module.getName());
  }

  /**
   * Test 4: Flipping the mnc flag to false.
   */
  @Test
  public void testSetMncFalse() {
    // Test 4
    module.setMnc(false);
    assertFalse(module.isMnc());
  }

  /**
   * Test 5: Flipping the mnc flag back to true.
   */
  @Test
  public void testSetMncTrue() {
    // Test 5
    module.setMnc(false);
    module.setMnc(true);
    assertTrue(module.isMnc());
  }

  /**
   * Test 6: Creating a module that's not mandatory non-condonable. 
   */
  @Test
  public void testConstructorMncFalse() {
    // Test 6
    Module nonMncModule = new Module("CS103", "Algorithms", false);
    assertFalse(nonMncModule.isMnc());
  }

  /**
   * Test 7: Checking out the toString method.
   */
  @Test
  public void testToString() {
    // Test 7
    String expected = "Module{code='CS101', name='Introduction to Computer Science', mnc=true}";
    assertEquals(expected, module.toString());
  }

  /**
   * Test 8: Comparing modules with the same code.
   */
  @Test
  public void testEqualsSameCode() {
    // Test 8
    Module sameModule = new Module("CS101", "Different Name", false);
    assertEquals(module, sameModule);
  }

  /**
   * Test 9: Comparing modules with different codes.
   */
  @Test
  public void testEqualsDifferentCode() {
    // Test 9
    Module differentModule = new Module("CS104", "Operating Systems", true);
    assertNotEquals(module, differentModule);
  }

  /**
   * Test 10: Ensuring hashCode is consistent with equals.
   */
  @Test
  public void testHashCodeConsistency() {
    // Test 10
    Module sameModule = new Module("CS101", "Different Name", false);
    assertEquals(module.hashCode(), sameModule.hashCode());
  }

  /**
   * Test 11: Comparing with null. Defo not equal.
   */
  @Test
  public void testEqualsNull() {
    // Test 11
    assertNotEquals(module, null);
  }

  /**
   * Test 12: Comparing with a different type.
   */
  @Test
  public void testEqualsDifferentObject() {
    // Test 12
    assertNotEquals(module, "Just a string");
  }

  /**
   * Test 13: Setting the code to null.
   */
  @Test
  public void testSetCodeNull() {
    // Test 13
    module.setCode(null);
    assertNull(module.getCode());
  }

  /**
   * Test 14: Setting the name to null.
   */
  @Test
  public void testSetNameNull() {
    // Test 14
    module.setName(null);
    assertNull(module.getName());
  }

  /**
   * Test 15: Constructing a module with a null code.
   */
  @Test
  public void testConstructorNullCode() {
    // Test 15
    Module nullCodeModule = new Module(null, "Some Name", true);
    assertNull(nullCodeModule.getCode());
  }

  /**
   * Test 16: Constructing a module with a null name.
   */
  @Test
  public void testConstructorNullName() {
    // Test 16
    Module nullNameModule = new Module("CS105", null, false);
    assertNull(nullNameModule.getName());
  }

  /**
   * Test 17: Comparing modules when both codes are null.
   */
  @Test
  public void testEqualsBothNullCodes() {
    // Test 17
    Module moduleA = new Module(null, "Name A", true);
    Module moduleB = new Module(null, "Name B", false);
    assertEquals(moduleA, moduleB);
  }

  /**
   * Test 18: Checking hashCode when code is null.
   */
  @Test
  public void testHashCodeNullCode() {
    // Test 18
    Module nullCodeModule = new Module(null, "Some Name", true);
    assertEquals(0, nullCodeModule.hashCode());
  }

  /**
   * Test 19: Checking toString when fields are null.
   */
  @Test
  public void testToStringNullFields() {
    // Test 19
    module.setCode(null);
    module.setName(null);
    String expected = "Module{code='null', name='null', mnc=true}";
    assertEquals(expected, module.toString());
  }

  /**
   * Test 20: Changing all the fields after creation.
   */
  @Test
  public void testChangeAllFields() {
    // Test 20
    module.setCode("CS106");
    module.setName("Databases");
    module.setMnc(false);

    assertEquals("CS106", module.getCode());
    assertEquals("Databases", module.getName());
    assertFalse(module.isMnc());
  }
}

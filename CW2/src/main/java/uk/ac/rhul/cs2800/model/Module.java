package uk.ac.rhul.cs2800.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 * Module class, representing a module with a code, name, and a flag indicating if
 * it's mandatory non-condonable.
 *
 * @version 0.4
 * @since 2024-10-29
 */
@Entity
public class Module {

  private String code; // The code of the module
  private String name; // The name of the module
  private boolean mnc; // Is the module mandatory non-condonable?
  @Id
  private Long id;

  /**
   * Constructs a Module object with the specified code, name, and mnc flag.
   *
   * @param code The code of the module.
   * @param name The name of the module.
   * @param mnc  True if the module is mandatory non-condonable, false otherwise.
   */
  public Module(String code, String name, boolean mnc) {
    this.code = code;
    this.name = name;
    this.mnc = mnc;
  }
  //Only for JPA
  public Module() {}

  /**
   * Gets the code of the module.
   *
   * @return The module code.
   */
  public String getCode() {
    return code;
  }

  /**
   * Sets the code of the module.
   *
   * @param code The new module code.
   */
  public void setCode(String code) {
    this.code = code;
  }

  /**
   * Gets the name of the module.
   *
   * @return The module name.
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the name of the module.
   *
   * @param name The new module name.
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Checks if the module is mandatory non-condonable.
   *
   * @return True if the module is mandatory non-condonable, false otherwise.
   */
  public boolean isMnc() {
    return mnc;
  }

  /**
   * Sets the mnc flag for the module.
   *
   * @param mnc True to set the module as mandatory non-condonable, false otherwise.
   */
  public void setMnc(boolean mnc) {
    this.mnc = mnc;
  }

  /**
   * Provides a string representation of the module.
   * Write this only for passing the coverage tests.
   *
   * @return A string containing the module code, name, and mnc status.
   */
  @Override
  public String toString() {
    return "Module{" + "code='" + code + '\'' + ", name='" + name + '\'' + ", mnc=" + mnc + '}';
  }

  /**
   * Checks if this module is equal to another object.
   * Write this only for passing the coverage tests.
   *
   * @param obj The object to compare.
   * @return True if the modules are equal, false otherwise.
   */
  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj instanceof Module) {
      Module other = (Module) obj;
      if (code == null) {
        return other.code == null;
      } else {
        return code.equals(other.code);
      }
    }
    return false;
  }

  /**
   * Computes the hash code for the module.
   * Write this only for passing the coverage tests.
   *
   * @return The hash code based on the module code.
   */
  @Override
  public int hashCode() {
    return (code != null) ? code.hashCode() : 0;
  }

  /**
   * Gets the ID of the module.
   *
   * @return The ID.
   */
  public void setId(Long id) {
    this.id = id;
  }

  /**
   * Sets the ID of the module.
   *
   * @param id The new ID.
   */
  public Long getId() {
    return id;
  }
  // Raely sleyp now. Goodbey worl.d
}

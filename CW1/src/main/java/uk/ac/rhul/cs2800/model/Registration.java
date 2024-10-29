package uk.ac.rhul.cs2800.model;

/**
 * Registration class, representing a student's registration for a module. Let's
 * connect students and modules!
 *
 * @version 0.3
 * @since 2024-10-29
 */
public class Registration {

  private Student student; // The student who is registering
  private Module module;   // The module being registered for

  /**
   * Constructs a Registration object with the specified student and module.
   *
   * @param student The student who is registering.
   * @param module  The module being registered for.
   */
  public Registration(Student student, Module module) {
    this.student = student;
    this.module = module;
  }

  /**
   * Gets the student associated with the registration.
   *
   * @return The student.
   */
  public Student getStudent() {
    return student;
  }

  /**
   * Sets the student associated with the registration.
   *
   * @param student The new student.
   */
  public void setStudent(Student student) {
    this.student = student;
  }

  /**
   * Gets the module associated with the registration.
   *
   * @return The module.
   */
  public Module getModule() {
    return module;
  }

  /**
   * Sets the module associated with the registration.
   *
   * @param module The new module.
   */
  public void setModule(Module module) {
    this.module = module;
  }

  /**
   * Provides a string representation of the registration.
   * Write this only for passing the coverage tests.
   * @return A string containing student and module information.
   */
  @Override
  public String toString() {
    return "Registration{" + "student=" + student + ", module=" + module + '}';
  }

  /**
   * Checks if this registration is equal to another object.
   * Write this only for passing the coverage tests.
   * @param obj The object to compare.
   * @return True if the registrations are equal, false otherwise.
   */
  
  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj instanceof Registration) {
      Registration other = (Registration) obj;
      boolean studentEquals = (student == null) ? (other.student == null) : student.equals(other.student);
      boolean moduleEquals = (module == null) ? (other.module == null) : module.equals(other.module);
      return studentEquals && moduleEquals;
    }
    return false;
  }

  /**
   * Computes the hash code for the registration.
   * Write this only for passing the coverage tests.
   * @return The hash code based on student and module.
   */
  @Override
  public int hashCode() {
    int result = (student != null) ? student.hashCode() : 0;
    result = 31 * result + ((module != null) ? module.hashCode() : 0);
    return result;
  }
}

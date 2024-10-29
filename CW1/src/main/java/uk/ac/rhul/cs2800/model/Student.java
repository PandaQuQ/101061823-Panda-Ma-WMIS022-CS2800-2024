package uk.ac.rhul.cs2800.model;

import java.util.ArrayList;
import java.util.List;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * The Student class represents a student with a id, name(first and last), username, email and
 * registered modules. It provides functionality to manage modules and calculate the student's
 * average grade.
 *
 * @version 0.1
 * @since 2024-10-29
 */

public class Student {
  private long id; // Student ID
  private String firstName; // Student first name
  private String lastName; // Student last name
  private String username; // Student username
  private String email; // Student email
  private List<Registration> registrations; // Modules that are registered by this student

  /**
   * Constructs a Student object with the ID and name.( will also initial the empty module)
   * 
   * @param id As the param's name....
   * @param firstName the little cutie's first name
   * @param lastName the little cutie's last name
   * @param username the little cutie's username
   * @param email the little cutie's email
   */

  public Student(long id, String firstName, String lastName, String username, String email) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
    this.registrations = new ArrayList<>();
  }

  /**
   * Calcs the average score from all registered modules.
   * 
   * @return The average score.
   * @throws NoGradeAvailableException if no grades are available.(very weird)
   */
  public float computeAverage() throws NoGradeAvailableException {
    if (registrations.isEmpty()) {
      throw new NoGradeAvailableException("No grades available.");
    }
    float total = 0;
    int count = 0;
    for (Registration registration : registrations) {
      Module module = registration.getModule();
      List<Grade> grades = module.getGrades();
      if (!grades.isEmpty()) {
        for (Grade grade : grades) {
          total += grade.score;
          count++;
        }
      }
    }
    if (count == 0) {
      throw new NoGradeAvailableException("No grades available in any module.");
    }
    return total / count;
  }
  /**
   * Adds a grade to a specified module.
   * 
   * @param module as the name.
   * @param grade The grade to be added.
   * @throws NoRegistrationException if the student isn't registered for the module.
   */
  public void addGrade(Module module, Grade grade) throws NoRegistrationException {
    Registration registration = findRegistration(module);
    if (registration == null) {
      throw new NoRegistrationException("Student is not registered for this module.");
    }
    module.getGrades().add(grade); // Add the grade directly to the module's grade list
  }



  /**
   * Gets the latest grade for a specified module.
   * 
   * @param module The module for which to get the grade.
   * @return The latest grade.
   * @throws NoRegistrationException if the student isn't registered for the module.
   * @throws NoGradeAvailableException if no grades are available.
   */
  public Grade getGrade(Module module) throws NoRegistrationException, NoGradeAvailableException {
    Registration registration = findRegistration(module);
    if (registration == null) {
      throw new NoRegistrationException("Student is not registered for this module.");
    }
    List<Grade> grades = module.getGrades();
    if (grades.isEmpty()) {
      throw new NoGradeAvailableException("No grade available for this module.");
    }
    return grades.get(grades.size() - 1); // Returns the latest grade
  }

  /**
   * Registers the student in a module.
   * 
   * @param module The module to register.
   */
  public void registerModule(Module module) {
    registrations.add(new Registration(this, module));
  }

  /**
   * Search if the student has the module registered
   * 
   * @param module As the name
   * @return registration/null if the module is registered then return it, if not return null
   */
  private Registration findRegistration(Module module) {
    for (Registration registration : registrations) {
      if (registration.getModule().equals(module)) {
        return registration;
      }
    }
    return null; // nah
  }

  /**
   * Id getter
   * 
   * @return Student ID.
   */
  public long getId() {
    return id;
  }

  /**
   * Id setter
   * 
   * @param id New student ID.
   */
  public void setId(long id) {
    this.id = id;
  }

  /**
   * First name getter 
   * No need for this but who knows when will I use it? I don't wanna write this
   * @return First name of the student.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * First name setter
   * 
   * @param firstName New first name of the student.
   */
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  /**
   * Last name getter
   * 
   * @return Last name of the student.
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * Last name setter
   * 
   * @param lastName New last name of the student.
   */
  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  /**
   * Username getter
   * 
   * @return Username of the student.
   */
  public String getUsername() {
    return username;
  }

  /**
   * Username setter
   * 
   * @param username New username of the student.
   */
  public void setUsername(String username) {
    this.username = username;
  }

  /**
   * Email getter
   * 
   * @return Email address of the student.
   */
  public String getEmail() {
    return email;
  }

  /**
   * Email setter
   * 
   * @param email New email address of the student.
   */
  public void setEmail(String email) {
    this.email = email;
  }
}

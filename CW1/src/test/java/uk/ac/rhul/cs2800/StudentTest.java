package uk.ac.rhul.cs2800.model;

import java.util.ArrayList;
import java.util.List;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * Represents a student with an ID, name (first and last), username, email, and registered modules.
 * Provides functionality to manage modules and calculate the student's average grade.
 *
 * @version 0.1
 * @since 2024-10-29
 */
public class Student {
  private long id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;
  private List<Registration> registrations;

  /**
   * Constructs a Student object with specified ID, name, username, and email.
   *
   * @param id Student ID.
   * @param firstName First name of the student.
   * @param lastName Last name of the student.
   * @param username Username of the student.
   * @param email Email address of the student.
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
   * Gets the student ID.
   * 
   * @return Student ID.
   */
  public long getId() {
    return id;
  }

  /**
   * Sets the student ID.
   * 
   * @param id New student ID.
   */
  public void setId(long id) {
    this.id = id;
  }

  /**
   * Gets the first name.
   * 
   * @return First name of the student.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Sets the first name.
   * 
   * @param firstName New first name of the student.
   */
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  /**
   * Gets the last name.
   * 
   * @return Last name of the student.
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * Sets the last name.
   * 
   * @param lastName New last name of the student.
   */
  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  /**
   * Gets the username.
   * 
   * @return Username of the student.
   */
  public String getUsername() {
    return username;
  }

  /**
   * Sets the username.
   * 
   * @param username New username of the student.
   */
  public void setUsername(String username) {
    this.username = username;
  }

  /**
   * Gets the email.
   * 
   * @return Email address of the student.
   */
  public String getEmail() {
    return email;
  }

  /**
   * Sets the email.
   * 
   * @param email New email address of the student.
   */
  public void setEmail(String email) {
    this.email = email;
  }

  /**
   * Gets the list of registrations.
   * 
   * @return List of registrations for the student.
   */
  public List<Registration> getRegistrations() {
    return registrations;
  }

  /**
   * Sets the list of registrations.
   * 
   * @param registrations New list of registrations.
   */
  public void setRegistrations(List<Registration> registrations) {
    this.registrations = registrations;
  }

  /**
   * Calculates the average score from all registered modules.
   * 
   * @return The average score.
   * @throws NoGradeAvailableException if no grades are available.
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
   * @param module The module to add the grade to.
   * @param grade The grade to be added.
   * @throws NoRegistrationException if the student isn't registered for the module.
   */
  public void addGrade(Module module, Grade grade) throws NoRegistrationException {
    Registration registration = findRegistration(module);
    if (registration == null) {
      throw new NoRegistrationException("Student is not registered for this module.");
    }
    module.getGrades().add(grade);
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
    return grades.get(grades.size() - 1);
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
   * Searches if the student has registered for a module.
   * 
   * @param module The module to search for.
   * @return The registration if found; otherwise, null.
   */
  private Registration findRegistration(Module module) {
    for (Registration registration : registrations) {
      if (registration.getModule().equals(module)) {
        return registration;
      }
    }
    return null;
  }
}

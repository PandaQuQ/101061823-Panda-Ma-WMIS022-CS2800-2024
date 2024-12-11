package uk.ac.rhul.cs2800.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * Student class, representing a student with personal details and
 * functionality to manage modules and grades.
 *
 * @version 0.5
 * @since 2024-10-29
 */
@Entity
public class Student {
  @Id
  private long id; // Student ID

  private String firstName; // Student's first name
  private String lastName; // Student's last name
  private String username; // Student's username
  private String email; // Student's email
  @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Grade> grades = new ArrayList<>(); // List of grades associated with the student
  @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Registration> registrations = new ArrayList<>(); // List of module registrations

  /**
   * Constructs a Student object with specified details.
   *
   * @param id        The student's ID.
   * @param firstName The student's first name.
   * @param lastName  The student's last name.
   * @param username  The student's username.
   * @param email     The student's email address.
   */
  public Student(long id, String firstName, String lastName, String username, String email) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
  }
  //Only for JPA
  /**
   * Constructs a Student object with default values.
   */

  public Student() {}

  /**
   * Constructs a Student object with specified details.
   *
   * @param l        The student's ID.
   * @param johnDoe The student's first name.
   */

  public Student(long l, String johnDoe) {
  }

  /**
  * Computes the average score from all grades.
  *
  * @return The average score.
  * @throws NoGradeAvailableException If no grades are available.
  */
  public float computeAverage() throws NoGradeAvailableException {
    if (grades.isEmpty()) {
      throw new NoGradeAvailableException("No grades available.");
    }
    float total = 0;
    for (Grade grade : grades) {
      total += grade.getScore();
    }
    return total / grades.size();
  }

  /**
   * Adds a grade to the student's list of grades.
   *
   * @param grade The grade to be added.
   */
  public void addGrade(Grade grade) throws NoRegistrationException {
    try {
      grades.add(grade);
    } catch (Exception e) {
      throw new NoRegistrationException("Student is already registered for this module.");
    }

  }

  /**
   * Retrieves the grade for a specified module.
   *
   * @param module The module for which to get the grade.
   * @return The grade for the specified module.
   * @throws NoGradeAvailableException If no grade is available for the module.
   */
  public Grade getGrade(Module module) throws NoGradeAvailableException {
    for (Grade grade : grades) {
      if (grade.getModule().equals(module)) {
        return grade;
      }
    }
    throw new NoGradeAvailableException("No grade available for this module.");
  }

  /**
   * Registers the student for a module.
   *
   * @param module The module to register.
   * @throws NoRegistrationException If the student is already registered for the module.
   */
  public void registerModule(Module module) throws NoRegistrationException {
    for (Registration registration : registrations) {
      if (registration.getModule().equals(module)) {
        throw new NoRegistrationException("Student is already registered for this module.");
      }
    }
    registrations.add(new Registration(this, module));
  }

  // Getters and Setters

  /**
   * Gets the student ID.
   *
   * @return The student ID.
   */
  public long getId() {
    return id;
  }

  /**
   * Sets the student ID.
   *
   * @param id The new student ID.
   */
  public void setId(long id) {
    this.id = id;
  }

  /**
   * Gets the student's first name.
   *
   * @return The first name.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Sets the student's first name.
   *
   * @param firstName The new first name.
   */
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  /**
   * Gets the student's last name.
   *
   * @return The last name.
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * Sets the student's last name.
   *
   * @param lastName The new last name.
   */
  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  /**
   * Gets the student's username.
   *
   * @return The username.
   */
  public String getUsername() {
    return username;
  }

  /**
   * Sets the student's username.
   *
   * @param username The new username.
   */
  public void setUsername(String username) {
    this.username = username;
  }

  /**
   * Gets the student's email address.
   *
   * @return The email address.
   */
  public String getEmail() {
    return email;
  }

  /**
   * Sets the student's email address.
   *
   * @param email The new email address.
   */
  public void setEmail(String email) {
    this.email = email;
  }

  /**
   * Gets the list of grades.
   *
   * @return The list of grades.
   */
  @JsonIgnore
  public List<Grade> getGrades() {
    return grades;
  }

  /**
   * Gets the list of registrations.
   *
   * @return The list of registrations.
   */
  public List<Registration> getRegistrations() {
    return registrations;
  }

  /**
   * toString method to represent the student as a string.
   *
   * @return The student as a string.
   */
  @Override
  public String toString() {
    return "Student{"
            + "id="
            + id
            + ", firstName='"
            + firstName
            + '\''
            + ", lastName='"
            + lastName
            + '\''
            + ", username='"
            + username
            + '\''
            + ", email='"
            + email
            + '\''
            + '}';
  }
}

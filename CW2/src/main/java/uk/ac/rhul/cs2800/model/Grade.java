package uk.ac.rhul.cs2800.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.util.Objects;

/**
 * Represents a grade with a score and an associated module.
 *
 * @version 0.5
 * @since 2024-10-29
 */
@Entity
public class Grade {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id; // Primary key for Grade entity

  private int score; // The score of the grade

  @ManyToOne
  @JoinColumn(name = "module_code", nullable = false)

  private Module module; // The module associated with this grade

  @ManyToOne
  @JoinColumn(name = "student_id", nullable = false)
  private Student student; // The student associated with this grade

  // Default constructor (required by JPA)
  /**
   * Constructs a Grade object with default values.
   */
  public Grade() {}
  /**
   * Constructs a Grade object with the specified score, student, and module.
   *
   * @param score   The score of the grade.
   * @param student The student associated with the grade.
   * @param module  The module associated with the grade.
   */
  // Parameterized constructor

  public Grade(int score, Student student, Module module) {
    this.score = score;
    this.student = student;
    this.module = module;
  }

  // Getters and setters
  /**
   * Gets the ID of the grade.
   *
   * @return The ID.
   */
  public Long getId() {
    return id;
  }

  /**
   * Sets the ID of the grade.
   *
   * @param id The new ID.
   */
  public void setId(Long id) {
    this.id = id;
  }

  /**
   * Gets the score of the grade.
   *
   * @return The score.
   */
  public int getScore() {
    return score;
  }

  /**
   * Sets the score of the grade.
   *
   * @param score The new score.
   */
  public void setScore(int score) {
    if (score < 0 || score > 100) {
      throw new IllegalArgumentException("Score must be between 0 and 100");
    }
    this.score = score;
  }

  /**
   * Gets the module associated with the grade.
   *
   * @return The module.
   */
  public Module getModule() {
    return module;
  }

  /**
   * Sets the module associated with the grade.
   *
   * @param module The new module.
   */
  public void setModule(Module module) {
    this.module = module;
  }
  /**
   * Gets the student associated with the grade.
   *
   * @return The student.
   */

  @JsonIgnore
  public Student getStudent() {
    return student;
  }
  /**
   * Sets the student associated with the grade.
   *
   * @param student The new student.
   */

  public void setStudent(Student student) {
    this.student = student;
  }

  /**
   * Returns a string representation of the grade.
   *
   * @return A string representation of the grade.
   */
  @Override
  public String toString() {
    return "Grade{"
            + "score="
            + score
            + ", student="
            + (student != null ? student.toString() : "null")
            + ", module="
            + (module != null ? module.toString() : "null")
            + '}';
  }

  /**
   * Compares this grade to another object for equality.
   *
   * @param o The object to compare to.
   * @return True if the objects are equal, false otherwise.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Grade grade = (Grade) o;
    return score == grade.score
            && Objects.equals(student, grade.student)
            && Objects.equals(module, grade.module);
  }

  /**
   * Generates a hash code for the grade.
   *
   * @return The hash code.
   */
  @Override
  public int hashCode() {
    return Objects.hash(score, student, module);
  }
}

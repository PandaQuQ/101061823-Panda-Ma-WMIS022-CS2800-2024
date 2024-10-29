package uk.ac.rhul.cs2800.model;

import java.util.ArrayList;
import java.util.List;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;

/**
 * This is the registration class for this system
 * 
 * @version 0.1
 * @since 2024-10-29
 */
public class Registration {
  private Student student;
  private Module module;
  private List<Grade> grades;

  /**
   * The constructor of Registration class
   * 
   * @param student The student class
   * @param module The student's module class
   */
  public Registration(Student student, Module module) {
    this.student = student;
    this.module = module;
    this.grades = new ArrayList<>();
  }

  /**
   * A simple module getter
   * 
   * @return module The module as the name
   */
  public Module getModule() {
    return module;
  }

  /**
   * A simple grade getter
   * 
   * @return grade The latest grade
   * @throws NoGradeAvailableException means no grades at all
   */
  public Grade getGrade() throws NoGradeAvailableException {
    if (grades.isEmpty()) {
      throw new NoGradeAvailableException("Bruh, their's no grade for you");
    }
    return grades.get(grades.size() - 1); // Only return the latest one
  }
}

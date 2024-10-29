package uk.ac.rhul.cs2800.model;

/**
 * Represents a grade with a score and an associated module.
 *
 * @version 0.3
 * @since 2024-10-29
 */
public class Grade {

  private int score; // The score of the grade
  private Module module; // The module associated with this grade

  /**
   * Constructs a Grade object with the specified score and module.
   *
   * @param score  The score of the grade.
   * @param module The module associated with the grade.
   */
  public Grade(int score, Module module) {
    this.score = score;
    this.module = module;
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
}

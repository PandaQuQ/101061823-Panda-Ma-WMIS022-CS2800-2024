package uk.ac.rhul.cs2800.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO class for the GradeRequest object.
 *
 * @version 0.1
 * @since 2024-11-21
 */

public class GradeRequest {
  @JsonProperty("student_id")
  private long studentId;

  @JsonProperty("module_code")
  private String moduleCode;

  private int score;

  public long getStudentId() {
    return studentId;
  }

  public void setStudentId(long studentId) {
    this.studentId = studentId;
  }

  public String getModuleCode() {
    return moduleCode;
  }

  public void setModuleCode(String moduleCode) {
    this.moduleCode = moduleCode;
  }

  public int getScore() {
    return score;
  }

  public void setScore(int score) {
    this.score = score;
  }
}

package uk.ac.rhul.cs2800.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Data Transfer Object for Grade requests.
 */
public class GradeRequest {
  @NotNull
  @JsonProperty("student_id")
  private String studentId;

  @NotBlank
  @JsonProperty("module_code")
  private String moduleCode;

  @Min(0)
  @Max(100)
  @JsonProperty("score")
  private String score;

  // Getters and setters

  public String getStudentId() {
    return studentId;
  }

  public void setStudentId(String studentId) {
    this.studentId = studentId;
  }

  public String getModuleCode() {
    return moduleCode;
  }

  public void setModuleCode(String moduleCode) {
    this.moduleCode = moduleCode;
  }

  public String getScore() {
    return score;
  }

  public void setScore(String score) {
    this.score = score;
  }
}

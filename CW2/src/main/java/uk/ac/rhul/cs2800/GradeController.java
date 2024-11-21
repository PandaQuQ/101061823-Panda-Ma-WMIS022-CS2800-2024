package uk.ac.rhul.cs2800;

import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Student;
import uk.ac.rhul.cs2800.repository.GradeRepository;
import uk.ac.rhul.cs2800.repository.ModuleRepository;
import uk.ac.rhul.cs2800.repository.StudentRepository;

/**
 * REST Controller for managing Grades.
 *
 * @version 0.2
 * @since 2024-11-18
 */
@RestController
@RequestMapping("/grades")
public class GradeController {
  @Autowired
  private GradeRepository gradeRepository;

  @Autowired
  private StudentRepository studentRepository;

  @Autowired
  private ModuleRepository moduleRepository;

  /**
   * Handles POST requests to create a new Grade.
   *
   * @param requestBody A map containing "studentId", "moduleCode", and "score".
   * @return ResponseEntity containing the created Grade or an error message.
   */
  @PostMapping("/addGrade")
  public ResponseEntity<?> addGrade(@RequestBody Map<String, String> requestBody) {
    try {
      // Parse the input parameters
      long studentId = Long.parseLong(requestBody.get("studentId"));
      String moduleCode = requestBody.get("moduleCode");
      int score = Integer.parseInt(requestBody.get("score"));

      // Retrieve the Student and Module
      Optional<Student> studentOpt = studentRepository.findById(studentId);
      Optional<Module> moduleOpt = moduleRepository.findByCode(moduleCode);

      if (studentOpt.isEmpty() || moduleOpt.isEmpty()) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          .body(Map.of("error", "Invalid studentId or moduleCode"));
      }

      Student student = studentOpt.get();
      Module module = moduleOpt.get();

      // Create and save the Grade
      Grade grade = new Grade(score, student, module);
      Grade savedGrade = gradeRepository.save(grade);

      return ResponseEntity.status(HttpStatus.CREATED).body(savedGrade);

    } catch (NumberFormatException e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(Map.of("error", "Invalid input: " + e.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(Map.of("error", "An error occurred: " + e.getMessage()));
    }
  }
}

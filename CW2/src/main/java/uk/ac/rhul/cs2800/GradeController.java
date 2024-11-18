package uk.ac.rhul.cs2800;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Student;

import java.util.Map;

@RestController
@RequestMapping("/grades")
public class GradeController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @PostMapping("/addGrade")
    public ResponseEntity<Grade> addGrade(@RequestBody Map<String, String> params) {
        // Extract parameters from request body
        long studentId = Long.parseLong(params.get("student_id"));
        String moduleCode = params.get("module_code");
        int score = Integer.parseInt(params.get("score"));

        // Find the student by ID
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));

        // Find the module by code
        Module module;
        module = moduleRepository.findByCode(moduleCode)
                .orElseThrow(() -> new RuntimeException("Module not found with code: " + moduleCode));

        // Create a new Grade object
        Grade grade = new Grade(score, module);

        // Add the grade to the student's record
        student.addGrade(grade);

        // Save the student back (assuming cascade persists the grade)
        studentRepository.save(student);

        // Return the saved Grade
        return ResponseEntity.ok(grade);
    }
}

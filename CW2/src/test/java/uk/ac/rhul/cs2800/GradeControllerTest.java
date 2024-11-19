package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.rhul.cs2800.model.Student;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.repository.StudentRepository;
import uk.ac.rhul.cs2800.repository.ModuleRepository;
import uk.ac.rhul.cs2800.repository.GradeRepository;

import java.util.Map;

/**
 * Integration tests for GradeController.
 */
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // Disable security filters for testing
public class GradeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private GradeRepository gradeRepository;

    @BeforeEach
    public void setUp() {
        // Clear all repositories before each test
        gradeRepository.deleteAll();
        studentRepository.deleteAll();
        moduleRepository.deleteAll();
    }

    /**
     * Test: Adding a grade with valid input.
     */
    @Test
    public void testAddGradeSuccess() throws Exception {
        // Create and save a test student
        Student student = new Student(1L, "John", "Doe", "johndoe", "john.doe@example.com");
        studentRepository.save(student);

        // Create and save a test module
        Module module = new Module("CS101", "Introduction to Computer Science", true);
        module.setCode("CS101"); // Explicitly set the code
        moduleRepository.save(module);

        // Assert the module is persisted correctly
        assertNotNull(moduleRepository.findByCode("CS101").orElse(null));

        // Prepare the request body
        Map<String, String> requestBody = Map.of(
                "studentId", "1",
                "moduleCode", "CS101",
                "score", "85"
        );

        // Execute the request and verify the response
        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.score").value(85))
                .andExpect(jsonPath("$.moduleCode").value("CS101"))
                .andExpect(jsonPath("$.student.id").value(1));
    }

    /**
     * Test: Adding a grade with invalid module code.
     */
    @Test
    public void testAddGradeInvalidModule() throws Exception {
        // Create and save a test student
        Student student = new Student(1L, "John", "Doe", "johndoe", "john.doe@example.com");
        studentRepository.save(student);

        // Prepare the request body with an invalid module code
        Map<String, String> requestBody = Map.of(
                "studentId", "1",
                "moduleCode", "CS999",
                "score", "85"
        );

        // Execute the request and verify the response
        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid studentId or moduleCode"));
    }

    /**
     * Test: Adding a grade with invalid student ID.
     */
    @Test
    public void testAddGradeInvalidStudent() throws Exception {
        // Create and save a test module
        Module module = new Module("CS101", "Introduction to Computer Science", true);
        module.setCode("CS101");
        moduleRepository.save(module);

        // Prepare the request body with an invalid student ID
        Map<String, String> requestBody = Map.of(
                "studentId", "99",
                "moduleCode", "CS101",
                "score", "85"
        );

        // Execute the request and verify the response
        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid studentId or moduleCode"));
    }

    /**
     * Test: Adding a grade with invalid score.
     */
    @Test
    public void testAddGradeInvalidScore() throws Exception {
        // Create and save a test student
        Student student = new Student(1L, "John", "Doe", "johndoe", "john.doe@example.com");
        studentRepository.save(student);

        // Create and save a test module
        Module module = new Module("CS101", "Introduction to Computer Science", true);
        module.setCode("CS101");
        moduleRepository.save(module);

        // Prepare the request body with an invalid score
        Map<String, String> requestBody = Map.of(
                "studentId", "1",
                "moduleCode", "CS101",
                "score", "invalid"
        );

        // Execute the request and verify the response
        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid input: For input string: \"invalid\""));
    }
}


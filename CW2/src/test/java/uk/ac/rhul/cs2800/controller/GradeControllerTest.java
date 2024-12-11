package uk.ac.rhul.cs2800.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Student;
import uk.ac.rhul.cs2800.repository.GradeRepository;
import uk.ac.rhul.cs2800.repository.ModuleRepository;
import uk.ac.rhul.cs2800.repository.StudentRepository;

/**
 * Test class for GradeController.
 *
 * @version 0.5
 * @since 2024-11-21
 */
@WebMvcTest(GradeController.class)
@Import(GradeControllerTest.TestConfig.class)
public class GradeControllerTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http.csrf(AbstractHttpConfigurer::disable);  // Disables CSRF for testing purposes
            return http.build();
        }

        @Bean
        public ObjectMapper objectMapper() {
            ObjectMapper mapper = new ObjectMapper();
            mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
            return mapper;
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GradeRepository gradeRepository;

    @MockBean
    private StudentRepository studentRepository;

    @MockBean
    private ModuleRepository moduleRepository;

    private Student student;
    private Module module;
    private Grade existingGrade;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        student = new Student(1L, "John", "Doe", "johndoe", "johndoe@example.com");
        module = new Module("CS2800", "Software Engineering", true);
        existingGrade = new Grade(75, student, module);
        existingGrade.setId(1L); // Set an ID for the existing grade
    }

    /**
     * Test for successfully adding a new grade (creating).
     */
    @Test
    @WithMockUser
    void addGradeSuccess_NewGrade() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(moduleRepository.findByCode("CS2800")).thenReturn(Optional.of(module));
        when(gradeRepository.findByStudentAndModule(student, module)).thenReturn(Optional.empty());
        when(gradeRepository.save(any(Grade.class))).thenAnswer(invocation -> {
            Grade grade = invocation.getArgument(0);
            grade.setId(2L); // Simulate saving by setting an ID
            return grade;
        });

        // Build JSON request matching the front-end format
        String requestBody = """
            {
              "student_id": 1,
              "module_code": "CS2800",
              "score": "85"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated());
    }

    /**
     * Test for successfully updating an existing grade.
     */
    @Test
    @WithMockUser
    void addGradeSuccess_UpdateExistingGrade() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(moduleRepository.findByCode("CS2800")).thenReturn(Optional.of(module));
        when(gradeRepository.findByStudentAndModule(student, module))
                .thenReturn(Optional.of(existingGrade));
        when(gradeRepository.save(any(Grade.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Build JSON request matching the front-end format
        String requestBody = """
            {
              "student_id": 1,
              "module_code": "CS2800",
              "score": "90"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk());
    }

    /**
     * Test for adding a grade with an invalid student ID.
     */
    @Test
    @WithMockUser
    void addGradeInvalidStudentId() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        // Build JSON request matching the front-end format
        String requestBody = """
            {
              "student_id": 1,
              "module_code": "CS2800",
              "score": "85"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade with an invalid module code.
     */
    @Test
    @WithMockUser
    void addGradeInvalidModuleCode() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(moduleRepository.findByCode("CS2800")).thenReturn(Optional.empty());

        // Build JSON request matching the front-end format
        String requestBody = """
            {
              "student_id": 1,
              "module_code": "CS2800",
              "score": "85"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade with invalid input format (non-numeric student ID).
     */
    @Test
    @WithMockUser
    void addGradeInvalidInputFormat() throws Exception {
        // Build JSON request with invalid student_id format
        String requestBody = """
            {
              "student_id": "invalid",
              "module_code": "CS2800",
              "score": "85"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for handling internal server error.
     */
    @Test
    @WithMockUser
    void addGradeInternalServerError() throws Exception {
        when(studentRepository.findById(1L)).thenThrow(new RuntimeException("Database error"));

        // Build JSON request matching the front-end format
        String requestBody = """
            {
              "student_id": 1,
              "module_code": "CS2800",
              "score": "85"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isInternalServerError());
    }

    /**
     * Test for adding a grade when the module code is missing.
     */
    @Test
    @WithMockUser
    void addGradeMissingModuleCode() throws Exception {
        // Build JSON request missing module_code
        String requestBody = """
            {
              "student_id": 1,
              "score": "85"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade when the student ID is missing.
     */
    @Test
    @WithMockUser
    void addGradeMissingStudentId() throws Exception {
        // Build JSON request missing student_id
        String requestBody = """
            {
              "module_code": "CS2800",
              "score": "85"
            }
            """;

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }
}

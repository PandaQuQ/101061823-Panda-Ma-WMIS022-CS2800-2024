package uk.ac.rhul.cs2800;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.test.context.support.WithMockUser;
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
 * @version 0.1
 * @since 2024-10-29
 */
@WebMvcTest(GradeController.class)
@Import(GradeControllerTest.TestSecurityConfig.class)
public class GradeControllerTest {

    @TestConfiguration
    static class TestSecurityConfig {
        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http.csrf(csrf -> csrf.disable());  // Disables CSRF for testing purposes
            return http.build();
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

    @Autowired
    private ObjectMapper objectMapper;

    private Student student;
    private Module module;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        student = new Student(1L, "John Doe");
        module = new Module("CS2800", "Software Engineering", true);
    }

    /**
     * Test for successfully adding a grade.
     */
    @Test
    @WithMockUser
    void addGradeSuccess() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(moduleRepository.findByCode("CS2800")).thenReturn(Optional.of(module));
        when(gradeRepository.save(new Grade(85, student, module))).thenReturn(new Grade(85, student, module));

        Map<String, String> requestBody = Map.of("studentId", "1", "moduleCode", "CS2800", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isCreated());
    }

    /**
     * Test for adding a grade with invalid studentId or moduleCode.
     */
    @Test
    @WithMockUser
    void addGradeInvalidStudentOrModule() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());
        when(moduleRepository.findByCode("CS2800")).thenReturn(Optional.empty());

        Map<String, String> requestBody = Map.of("studentId", "1", "moduleCode", "CS2800", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade with invalid input format.
     */
    @Test
    @WithMockUser
    void addGradeInvalidInputFormat() throws Exception {
        Map<String, String> requestBody = Map.of("studentId", "invalid", "moduleCode", "CS2800", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for handling internal server error.
     */
    @Test
    @WithMockUser
    void addGradeInternalServerError() throws Exception {
        when(studentRepository.findById(1L)).thenThrow(new RuntimeException("Database error"));

        Map<String, String> requestBody = Map.of("studentId", "1", "moduleCode", "CS2800", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isInternalServerError());
    }

    /**
     * Test for adding a grade when module is missing.
     */
    @Test
    @WithMockUser
    void addGradeModuleMissing() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(moduleRepository.findByCode("CS2800")).thenReturn(Optional.empty());

        Map<String, String> requestBody = Map.of("studentId", "1", "moduleCode", "CS2800", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade when student is missing.
     */
    @Test
    @WithMockUser
    void addGradeStudentMissing() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());
        when(moduleRepository.findByCode("CS2800")).thenReturn(Optional.of(module));

        Map<String, String> requestBody = Map.of("studentId", "1", "moduleCode", "CS2800", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade with missing module code.
     */
    @Test
    @WithMockUser
    void addGradeMissingModuleCode() throws Exception {
        Map<String, String> requestBody = Map.of("studentId", "1", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade with missing student ID.
     */
    @Test
    @WithMockUser
    void addGradeMissingStudentId() throws Exception {
        Map<String, String> requestBody = Map.of("moduleCode", "CS2800", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade with invalid module code format.
     */
    @Test
    @WithMockUser
    void addGradeInvalidModuleCodeFormat() throws Exception {
        Map<String, String> requestBody = Map.of("studentId", "1", "moduleCode", "!@#InvalidCode", "score", "85");

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }
}

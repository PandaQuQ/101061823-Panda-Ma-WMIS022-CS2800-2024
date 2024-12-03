package uk.ac.rhul.cs2800;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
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
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.rhul.cs2800.controller.GradeController;
import uk.ac.rhul.cs2800.dto.GradeRequest;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Student;
import uk.ac.rhul.cs2800.repository.GradeRepository;
import uk.ac.rhul.cs2800.repository.ModuleRepository;
import uk.ac.rhul.cs2800.repository.StudentRepository;

import java.util.Optional;

/**
 * Test class for GradeController.
 *
 * @version 0.3
 * @since 2024-11-21
 */
@WebMvcTest(GradeController.class)
@Import(GradeControllerTest.TestSecurityConfig.class)
public class GradeControllerTest {

    @TestConfiguration
    static class TestSecurityConfig {
        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http.csrf(AbstractHttpConfigurer::disable);  // Disables CSRF for testing purposes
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
        student = new Student(1L, "John", "Doe", "johndoe", "johndoe@example.com");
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
        when(gradeRepository.save(any(Grade.class))).thenReturn(new Grade(85, student, module));

        GradeRequest requestBody = new GradeRequest();
        requestBody.setStudentId(1L);
        requestBody.setModuleCode("CS2800");
        requestBody.setScore(85);

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isCreated());
    }

    /**
     * Test for adding a grade with an invalid student ID.
     */
    @Test
    @WithMockUser
    void addGradeInvalidStudentId() throws Exception {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        GradeRequest requestBody = new GradeRequest();
        requestBody.setStudentId(1L);
        requestBody.setModuleCode("CS2800");
        requestBody.setScore(85);

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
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

        GradeRequest requestBody = new GradeRequest();
        requestBody.setStudentId(1L);
        requestBody.setModuleCode("CS2800");
        requestBody.setScore(85);

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade with invalid input format (non-numeric student ID).
     */
    @Test
    @WithMockUser
    void addGradeInvalidInputFormat() throws Exception {
        String requestBody = """
                {
                  "student_id": "invalid",
                  "module_code": "CS2800",
                  "score": 85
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

        GradeRequest requestBody = new GradeRequest();
        requestBody.setStudentId(1L);
        requestBody.setModuleCode("CS2800");
        requestBody.setScore(85);

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isInternalServerError());
    }

    /**
     * Test for adding a grade when the module code is missing.
     */
    @Test
    @WithMockUser
    void addGradeMissingModuleCode() throws Exception {
        GradeRequest requestBody = new GradeRequest();
        requestBody.setStudentId(1L);
        requestBody.setScore(85);

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Test for adding a grade when the student ID is missing.
     */
    @Test
    @WithMockUser
    void addGradeMissingStudentId() throws Exception {
        GradeRequest requestBody = new GradeRequest();
        requestBody.setModuleCode("CS2800");
        requestBody.setScore(85);

        mockMvc.perform(post("/grades/addGrade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isBadRequest());
    }
}

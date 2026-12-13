package lk.ousl.lab6369.studentmanagement.controller;

import lk.ousl.lab6369.studentmanagement.entity.Student;
import lk.ousl.lab6369.studentmanagement.exception.GlobalExceptionHandler;
import lk.ousl.lab6369.studentmanagement.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = standaloneSetup(new StudentController(studentService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void getStudentByIdReturnsNotFoundWhenStudentDoesNotExist() throws Exception {
        when(studentService.getStudentById(1L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getStudentByIdReturnsOkWhenStudentExists() throws Exception {
        Student student = new Student();
        student.setId(1L);
        student.setStudentNumber("STU001");
        when(studentService.getStudentById(1L)).thenReturn(Optional.of(student));

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk());
    }

    @Test
    void createStudentReturnsBadRequestForInvalidData() throws Exception {
        String invalidStudent = """
                {
                  "studentNumber": "",
                  "firstName": "",
                  "lastName": "",
                  "email": "invalid-email",
                  "course": ""
                }
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(APPLICATION_JSON)
                        .content(invalidStudent))
                .andExpect(status().isBadRequest());
    }
}

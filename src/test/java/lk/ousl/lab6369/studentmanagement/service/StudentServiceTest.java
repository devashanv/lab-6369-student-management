package lk.ousl.lab6369.studentmanagement.service;

import lk.ousl.lab6369.studentmanagement.entity.Student;
import lk.ousl.lab6369.studentmanagement.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudentSavesAndReturnsStudent() {
        Student student = createStudent();
        when(studentRepository.save(student)).thenReturn(student);

        Student savedStudent = studentService.createStudent(student);

        assertEquals(student, savedStudent);
        verify(studentRepository).save(student);
    }

    @Test
    void updateStudentChangesStudentDetails() {
        Student existingStudent = createStudent();
        existingStudent.setId(1L);
        Student updatedDetails = createStudent();
        updatedDetails.setFirstName("Updated");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(existingStudent));
        when(studentRepository.save(any(Student.class))).thenReturn(existingStudent);

        Optional<Student> result = studentService.updateStudent(1L, updatedDetails);

        assertTrue(result.isPresent());
        assertEquals("Updated", result.get().getFirstName());
        verify(studentRepository).save(existingStudent);
    }

    @Test
    void deleteStudentReturnsFalseWhenStudentDoesNotExist() {
        when(studentRepository.existsById(1L)).thenReturn(false);

        boolean deleted = studentService.deleteStudent(1L);

        assertTrue(!deleted);
    }

    private Student createStudent() {
        Student student = new Student();
        student.setStudentNumber("STU001");
        student.setFirstName("Test");
        student.setLastName("Student");
        student.setEmail("test@example.com");
        student.setCourse("Computing");
        return student;
    }
}

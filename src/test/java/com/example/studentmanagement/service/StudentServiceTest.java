
package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId("101");
        student.setName("Rahul");
        student.setAge(22);
        student.setEmail("rahul@gmail.com");
    }

    @Test
    void addStudentTest() {
        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.addStudent(student);

        assertEquals("Rahul", result.getName());
        verify(studentRepository).save(student);
    }

    @Test
    void getAllStudentsTest() {
        when(studentRepository.findAll()).thenReturn(List.of(student));

        List<Student> result = studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Rahul", result.get(0).getName());
    }

    @Test
    void getStudentByIdTest() {
        when(studentRepository.findById("101"))
                .thenReturn(Optional.of(student));

        Optional<Student> result = studentService.getStudentById("101");

        assertTrue(result.isPresent());
        assertEquals("Rahul", result.get().getName());
    }

    @Test
    void updateStudentTest() {
        Student updated = new Student();
        updated.setName("Arjun");
        updated.setAge(23);
        updated.setEmail("arjun@gmail.com");

        when(studentRepository.findById("101"))
                .thenReturn(Optional.of(student));

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Optional<Student> result =
                studentService.updateStudent("101", updated);

        assertTrue(result.isPresent());
        assertEquals("Arjun", result.get().getName());
        assertEquals(23, result.get().getAge());
    }

    @Test
    void deleteStudentTest() {
        when(studentRepository.existsById("101")).thenReturn(true);

        boolean result = studentService.deleteStudent("101");

        assertTrue(result);
        verify(studentRepository).deleteById("101");
    }

    @Test
    void deleteMissingStudentTest() {
        when(studentRepository.existsById("999")).thenReturn(false);

        boolean result = studentService.deleteStudent("999");

        assertFalse(result);
        verify(studentRepository, never()).deleteById("999");
    }
}

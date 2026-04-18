package com.example.Student;

import com.example.Student.dto.StudentDTO;
import com.example.Student.exception.StudentNotFoundException;
import com.example.Student.model.Student;
import com.example.Student.repository.StudentRepo;
import com.example.Student.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {
@Mock
private StudentRepo studentRepo;
@InjectMocks
    private StudentServiceImpl studentService;
private Student student;
private StudentDTO studentDTO;

@BeforeEach
    void setUp(){
    student = new Student();
    student.setId(1L);
    student.setName("Salton");
    student.setEmail("salton@gmail.com");
    student.setCourse("software Engineer");
    student.setYear(2);

    studentDTO = new StudentDTO();
    studentDTO.setName("Salton");
    studentDTO.setEmail("salton@gmail.com");
    studentDTO.setCourse("software Engineer");
    studentDTO.setYear(2);

}
@Test
    void createStudent_ShouldReturnCreateStudent(){
    when(studentRepo.save(any(Student.class))).thenReturn(student);
    Student result = studentService.createStudent(studentDTO);
    assertNotNull(result);
    assertEquals("Salton",result.getName());
    assertEquals("salton@gmail.com",result.getEmail());
    assertEquals("software Engineer",result.getCourse());
    assertEquals(2,result.getYear());
    verify(studentRepo,times(1)).save(any(Student.class));
}

@Test
    void getAllStudent_ShouldReturnAllStudents(){
    Student student2 = new Student();
    student2.setId(2L);
    student2.setName("John");
   when(studentRepo.findAll()).thenReturn(Arrays.asList(student,student2));
    List<Student> result = studentService.getAllStudents();
    assertNotNull(result);
    assertEquals(2, result.size());
    verify(studentRepo, times(1)).findAll();

}
@Test
    void getStudentById_WhenFound_ShouldReturnStudent(){
    when(studentRepo.findById(1L)).thenReturn(Optional.of(student));
    Optional<Student> result = studentService.getStudentById(1L);
    assertTrue(result.isPresent());
    assertEquals("Salton",result.get().getName());
    verify(studentRepo,times(1)).findById(1L);

}
@Test
    void getStudentById_whenNotFound_ShouldThrowException(){
    when(studentRepo.findById(999L)).thenReturn(Optional.empty());
    assertThrows(StudentNotFoundException.class,() ->studentService.getStudentById(999L));
    verify(studentRepo,times(1)).findById(999L);
}
@Test
    void updateStudent_WhenFound_ShouldReturnStudent(){
    when(studentRepo.findById(1L)).thenReturn(Optional.of(student));
    when(studentRepo.save(any(Student.class))).thenReturn(student);
    studentDTO.setName("Salton updated");

    Student result = studentService.updateStudent(1L,studentDTO);
    assertNotNull(result);

    verify(studentRepo,times(1)).findById(1L);
    verify(studentRepo,times(1)).save(any(Student.class));
}
@Test
    void updateStudent_WhenNotFound_ShouldThrowException(){
    when(studentRepo.findById(999L)).thenReturn(Optional.empty());
    assertThrows(StudentNotFoundException.class,() -> studentService.updateStudent(999L,studentDTO));

}

@Test
    void deleteStudent_WhenFound_ShouldReturnTrue(){
    when(studentRepo.existsById(1L)).thenReturn(true);
    doNothing().when(studentRepo).deleteById(1L);
    boolean result = studentService.deleteStudent(1L);
    assertTrue(result);
    verify(studentRepo,times(1)).deleteById(1L);

}
    @Test
    void deleteStudent_WhenNotFound_ShouldThrowException() {
        // ARRANGE
       when(studentRepo.existsById(999L)).thenReturn(false);

        // ACT and ASSERT
        assertThrows(StudentNotFoundException.class,
                () -> studentService.deleteStudent(999L));
    }
}

package com.example.Student.service;

import com.example.Student.dto.StudentDTO;
import com.example.Student.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    Student createStudent(StudentDTO studentDTO);
    List<Student> getAllStudents();
    Optional<Student> getStudentById(Long id);
    Student updateStudent(Long id ,StudentDTO studentDTO );
    boolean deleteStudent(Long id);
}

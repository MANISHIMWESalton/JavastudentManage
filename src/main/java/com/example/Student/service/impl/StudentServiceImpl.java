package com.example.Student.service.impl;

import com.example.Student.dto.StudentDTO;
import com.example.Student.exception.StudentNotFoundException;
import com.example.Student.model.Student;
import com.example.Student.repository.StudentRepo;
import com.example.Student.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public  class StudentServiceImpl implements StudentService {
    private final StudentRepo repo;
    public StudentServiceImpl(StudentRepo repo){
        this.repo = repo;
    }

    @Override
    public Student createStudent(StudentDTO studentDTO){
        Student student = new Student();
        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        student.setCourse(studentDTO.getCourse());
        student.setYear(studentDTO.getYear());

        return repo.save(student);
    }
    @Override
    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    @Override
    public Optional<Student> getStudentById(Long id){
        return Optional.of(repo.findById(id).orElseThrow(() -> new StudentNotFoundException(id)));

    }
    @Override
    public Student updateStudent(Long id,StudentDTO studentDTO){
        Student  student = repo.findById(id).orElseThrow( ()->new StudentNotFoundException(id));

            student.setName(studentDTO.getName());
            student.setEmail(studentDTO.getEmail());
            student.setCourse(studentDTO.getCourse());
            student.setYear(studentDTO.getYear());

            return repo.save(student);

    }
    @Override
    public boolean deleteStudent(Long id){
        if (!repo.existsById(id)){
           throw new StudentNotFoundException(id);
        }
           repo.deleteById(id);

            return true;

    }
}

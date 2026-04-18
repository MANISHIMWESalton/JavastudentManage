package com.example.Student.controller;

import com.example.Student.apiResponse.StudentApiResponse;
import com.example.Student.dto.StudentDTO;
import com.example.Student.model.Student;
import com.example.Student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@Tag(name="Student Management",description = "APIs for managing student")

public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service)
    {
        this.service = service;
    }

    @PostMapping
    @Operation(
            summary = "Create a new Student"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",description = "Student created successfully"),
            @ApiResponse(responseCode = "400",description = "Invalid input")
    })
    public ResponseEntity<StudentApiResponse<Student>> createStudent(@Valid @RequestBody StudentDTO studentDTO){
        Student created = service.createStudent(studentDTO);
    return new ResponseEntity<>(new StudentApiResponse<>("Student created successfully",created),  HttpStatus.CREATED);
    }
    @GetMapping
@Operation(
        summary = "Get all students "
)
    @ApiResponses( value = {

            @ApiResponse(responseCode = "200",
                    description = "Students got successfully"),
            @ApiResponse(responseCode = "404",
                    description = "Invalid request")})

    public ResponseEntity<StudentApiResponse<List<Student>>> getAllStudents(){
        List<Student> getAllStudent = service.getAllStudents();
        return new ResponseEntity<>(new StudentApiResponse<>("Student retrieved successfully",getAllStudent) ,HttpStatus.OK);
    }
@GetMapping("/{id}")
@Operation(
        summary = "Get student by id"
)
@ApiResponses( value = {
        @ApiResponse(responseCode = "200",description = "Student retrieved successfully by id"),
        @ApiResponse(responseCode = "404",description = "invalid id")

}

)
    public ResponseEntity<StudentApiResponse<Student>> getStudentById(@PathVariable Long id ){
        return service.getStudentById(id).map(student -> new  ResponseEntity<>(
                new StudentApiResponse<>("Student retrieved successfully by id",student), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
@PutMapping("/{id}")
@Operation(
        summary = "Update student "
)
@ApiResponses(value = {
        @ApiResponse(responseCode = "200",description = "student updated successfully"),
        @ApiResponse(responseCode = "404",description = "Student not found"),
        @ApiResponse(responseCode = "400",description = "invalid input")
})
    public ResponseEntity<StudentApiResponse<Student>>updateStudent(@PathVariable Long id, @RequestBody @Valid StudentDTO studentDTO){
        Student updatedStudent = service.updateStudent(id,studentDTO);
            return new ResponseEntity<>(
                    new StudentApiResponse<>("student updated successfully",updatedStudent) ,HttpStatus.OK);
}
@DeleteMapping("/{id}")
@Operation(
        summary = "Delete student"
)
@ApiResponses(
        value = {
                @ApiResponse(responseCode = "204",description = "Student deleted successfully"),
                @ApiResponse(responseCode = "404",description = "Student not found")
        }
)
    public ResponseEntity<StudentApiResponse<Student>> deleteStudent(@PathVariable Long id){
        if(service.deleteStudent(id)){
            return new ResponseEntity<>(new StudentApiResponse<>("Student deleted successfully",null), HttpStatus.NO_CONTENT);
        }
return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}

}

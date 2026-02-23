package com.example.lab_4.Controller;

import com.example.lab_4.DTO.FullStudentRequestDto;
import com.example.lab_4.DTO.FullStudentResponseDto;
import com.example.lab_4.Service.CourseService;
import com.example.lab_4.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    private final CourseService courseService;
    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }
    @GetMapping({"/",""})
    public ResponseEntity<List<FullStudentResponseDto>> getAllStudents() {
        List<FullStudentResponseDto> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(students);
    }
    @GetMapping("/{id}")
    public ResponseEntity<FullStudentResponseDto> getStudentById(@PathVariable Long id) {
        FullStudentResponseDto student = studentService.getStudentById(id);
        /*if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }*/
        return ResponseEntity.ok(student);
    }
    @PostMapping({"/",""})
    public ResponseEntity<FullStudentResponseDto> createStudent(@Valid @RequestBody FullStudentRequestDto student) {
        FullStudentResponseDto studentResponse = studentService.createStudent(student);
        /*if (studentResponse == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }*/
        return ResponseEntity.status(HttpStatus.CREATED).body(studentResponse);
    }
    @PostMapping("/{stud_id}/courses/{course_id}")
    public ResponseEntity<FullStudentResponseDto> enrollStudent(@PathVariable Long stud_id, @PathVariable Long course_id) {
        courseService.enrollStudent(stud_id, course_id);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<FullStudentResponseDto> updateStudent(@PathVariable Long id, @Valid @RequestBody FullStudentRequestDto student) {
        studentService.updateStudent(id,student);
        FullStudentResponseDto studentResponse = studentService.getStudentById(id);
        return ResponseEntity.ok(studentResponse);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

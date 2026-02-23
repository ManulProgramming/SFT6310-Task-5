package com.example.lab_4.Controller;

import com.example.lab_4.DTO.CourseRequestDto;
import com.example.lab_4.DTO.CourseResponseDto;
import com.example.lab_4.DTO.LessonRequestDto;
import com.example.lab_4.DTO.LessonResponseDto;
import com.example.lab_4.Service.CourseService;
import com.example.lab_4.Service.LessonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;
    private final LessonService lessonService;

    public CourseController(CourseService courseService, LessonService lessonService) {
        this.courseService = courseService;
        this.lessonService = lessonService;
    }
    @GetMapping({"/",""})
    public ResponseEntity<List<CourseResponseDto>> getAllCourses() {
        List<CourseResponseDto> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(courses);
    }
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDto> getCourseById(@PathVariable Long id) {
        CourseResponseDto course = courseService.getCourseById(id);
        if (course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(course);
    }
    @PostMapping({"/",""})
    public ResponseEntity<CourseResponseDto> createCourse(@Valid @RequestBody CourseRequestDto course) {
        CourseResponseDto courseResponse = courseService.createCourse(course);
        if (courseResponse == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(courseResponse);
    }
    @PostMapping("{course_id}/lessons")
    public ResponseEntity<List<LessonResponseDto>> createLessons(@PathVariable Long course_id, @Valid @RequestBody List<LessonRequestDto> lessons) {
        List<LessonResponseDto> lessonsResponse = lessonService.createLessonsForCourse(course_id,lessons);
        if (lessonsResponse.isEmpty()) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(lessonsResponse);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDto> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequestDto course) {
        courseService.updateCourse(id,course);
        CourseResponseDto courseResponse = courseService.getCourseById(id);
        return ResponseEntity.ok(courseResponse);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

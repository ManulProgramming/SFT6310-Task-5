package com.example.lab_4.Controller;

import com.example.lab_4.DTO.LessonRequestDto;
import com.example.lab_4.DTO.LessonResponseDto;
import com.example.lab_4.Service.LessonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/lessons")
public class LessonController {
    private final LessonService lessonService;
    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }
    @GetMapping({"/",""})
    public ResponseEntity<List<LessonResponseDto>> getAllLessons() {
        List<LessonResponseDto> lessons = lessonService.getAllLessons();
        if (lessons.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(lessons);
    }
    @GetMapping("/{id}")
    public ResponseEntity<LessonResponseDto> getLessonById(@PathVariable Long id) {
        LessonResponseDto lesson = lessonService.getLessonById(id);
        if (lesson == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(lesson);
    }
    @PostMapping({"/",""})
    public ResponseEntity<LessonResponseDto> createLesson(@Valid @RequestBody LessonRequestDto lesson) {
        LessonResponseDto lessonResponse = lessonService.createLesson(lesson);
        if (lessonResponse == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(lessonResponse);
    }
    @PutMapping("/{id}")
    public ResponseEntity<LessonResponseDto> updateLesson(@PathVariable Long id, @Valid @RequestBody LessonRequestDto lesson) {
        lessonService.updateLesson(id,lesson);
        LessonResponseDto lessonResponse = lessonService.getLessonById(id);
        return ResponseEntity.ok(lessonResponse);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteLesson(@PathVariable Long id) {
        lessonService.deleteLesson(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

package com.example.lab_4.Service;

import com.example.lab_4.DTO.LessonRequestDto;
import com.example.lab_4.DTO.LessonResponseDto;
import com.example.lab_4.Model.Lesson;
import com.example.lab_4.Repository.LessonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonService {
    private final LessonRepository lessonRepository;
    public LessonService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
        lessonRepository.createTable();
    }
    private LessonResponseDto toDto(Lesson lesson) {
        LessonResponseDto lessonResponseDto = new LessonResponseDto();
        lessonResponseDto.setId(lesson.getId());
        lessonResponseDto.setCourse_id(lesson.getCourse_id());
        lessonResponseDto.setTopic(lesson.getTopic());
        lessonResponseDto.setDuration(lesson.getDuration());
        return lessonResponseDto;
    }
    public List<LessonResponseDto> getAllLessons() {
        List<Lesson> lessons = lessonRepository.findAll();
        return lessons.stream().map(this::toDto).collect(Collectors.toList());
    }
    public LessonResponseDto getLessonById(Long id) {
        return toDto(lessonRepository.findById(id));
    }
    public List<LessonResponseDto> getLessonsByCourseId(Long course_id) {
        return lessonRepository.findByCourseId(course_id).stream().map(this::toDto).collect(Collectors.toList());
    }
    public LessonResponseDto createLesson(LessonRequestDto lessonRequestDto) {
        Lesson lesson = new Lesson();
        lesson.setCourse_id(lessonRequestDto.getCourse_id());
        lesson.setTopic(lessonRequestDto.getTopic());
        lesson.setDuration(lessonRequestDto.getDuration());
        return toDto(lessonRepository.create(lesson));
    }
    public void updateLesson(Long id, LessonRequestDto lessonRequestDto) {
        Lesson lesson = new Lesson();
        lesson.setCourse_id(lessonRequestDto.getCourse_id());
        lesson.setTopic(lessonRequestDto.getTopic());
        lesson.setDuration(lessonRequestDto.getDuration());
        lessonRepository.update(id, lesson);
    }
    @Transactional
    public List<LessonResponseDto> createLessonsForCourse(Long course_id, List<LessonRequestDto> lessons) {
        for (LessonRequestDto lesson : lessons) {
            lesson.setCourse_id(course_id);
            createLesson(lesson);
        }
        return getLessonsByCourseId(course_id);
    }
    public void deleteLesson(Long id) {
        lessonRepository.delete(id);
    }
}

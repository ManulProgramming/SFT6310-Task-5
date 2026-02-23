package com.example.lab_4.Service;

import com.example.lab_4.DTO.CourseRequestDto;
import com.example.lab_4.DTO.CourseResponseDto;
import com.example.lab_4.Model.Course;
import com.example.lab_4.Repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
        courseRepository.createTable();
    }
    private CourseResponseDto toDto(Course course) {
        CourseResponseDto courseResponseDto = new CourseResponseDto();
        courseResponseDto.setId(course.getId());
        courseResponseDto.setTitle(course.getTitle());
        courseResponseDto.setCredits(course.getCredits());
        return courseResponseDto;
    }
    public List<CourseResponseDto> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream().map(this::toDto).collect(Collectors.toList());
    }
    public CourseResponseDto getCourseById(Long id) {
        return toDto(courseRepository.findById(id));
    }
    public CourseResponseDto createCourse(CourseRequestDto courseRequestDto) {
        Course course = new Course();
        course.setTitle(courseRequestDto.getTitle());
        course.setCredits(courseRequestDto.getCredits());
        return toDto(courseRepository.create(course));
    }
    public void updateCourse(Long id, CourseRequestDto courseRequestDto) {
        Course course = new Course();
        course.setTitle(courseRequestDto.getTitle());
        course.setCredits(courseRequestDto.getCredits());
        courseRepository.update(id, course);
    }
    public void enrollStudent(Long stud_id, Long course_id) {
        courseRepository.enrollStudent(stud_id, course_id);
    }
    public void deleteCourse(Long id) {
        courseRepository.delete(id);
    }
}

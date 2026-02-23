package com.example.lab_4;

import com.example.lab_4.Repository.CourseRepository;
import com.example.lab_4.Repository.LessonRepository;
import com.example.lab_4.Repository.StudentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

@Service
class AllServices {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;
    public AllServices(StudentRepository studentRepository, CourseRepository courseRepository, LessonRepository lessonRepository) {
        this.studentRepository = studentRepository;
        studentRepository.createTable();
        this.courseRepository = courseRepository;
        courseRepository.createTable();
        this.lessonRepository = lessonRepository;
        lessonRepository.createTable();
    }
}

@SpringBootApplication
public class Lab4Application {

    public static void main(String[] args) {
        SpringApplication.run(Lab4Application.class, args);
    }

}

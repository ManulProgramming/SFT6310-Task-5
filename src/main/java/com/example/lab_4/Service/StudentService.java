package com.example.lab_4.Service;

import com.example.lab_4.DTO.FullStudentRequestDto;
import com.example.lab_4.DTO.FullStudentResponseDto;
import com.example.lab_4.Model.FullStudent;
import com.example.lab_4.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        studentRepository.createTable();
    }
    private FullStudentResponseDto toDto(FullStudent student) {
        FullStudentResponseDto studentResponseDto = new FullStudentResponseDto();
        studentResponseDto.setId(student.getId());
        studentResponseDto.setFirstName(student.getFirstName());
        studentResponseDto.setLastName(student.getLastName());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setAge(student.getAge());
        studentResponseDto.setAddress(student.getAddress());
        studentResponseDto.setPhone(student.getPhone());
        studentResponseDto.setBirthDate(student.getBirthDate());
        return studentResponseDto;
    }
    public List<FullStudentResponseDto> getAllStudents() {
        List<FullStudent> students = studentRepository.findAll();
        return students.stream().map(this::toDto).collect(Collectors.toList());
    }
    public FullStudentResponseDto getStudentById(Long id) {
        return toDto(studentRepository.findById(id));
    }
    public FullStudentResponseDto createStudent(FullStudentRequestDto studentRequestDto) {
        FullStudent student = new FullStudent();
        student.setFirstName(studentRequestDto.getFirstName());
        student.setLastName(studentRequestDto.getLastName());
        student.setEmail(studentRequestDto.getEmail());
        student.setAge(studentRequestDto.getAge());
        student.setAddress(studentRequestDto.getAddress());
        student.setPhone(studentRequestDto.getPhone());
        student.setBirthDate(studentRequestDto.getBirthDate());
        return toDto(studentRepository.create(student));
    }
    public void updateStudent(Long id, FullStudentRequestDto studentRequestDto) {
        FullStudent student = new FullStudent();
        student.setFirstName(studentRequestDto.getFirstName());
        student.setLastName(studentRequestDto.getLastName());
        student.setEmail(studentRequestDto.getEmail());
        student.setAge(studentRequestDto.getAge());
        student.setAddress(studentRequestDto.getAddress());
        student.setPhone(studentRequestDto.getPhone());
        student.setBirthDate(studentRequestDto.getBirthDate());
        studentRepository.update(id, student);
    }
    public void deleteStudent(Long id) {
        studentRepository.delete(id);
    }
}

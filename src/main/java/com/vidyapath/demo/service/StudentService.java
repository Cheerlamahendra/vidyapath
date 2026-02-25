package com.vidyapath.demo.service;

import com.vidyapath.demo.entity.Student;
import com.vidyapath.demo.repository.StudentRepository;
import com.vidyapath.demo.requestDTO.StudentRequestDTO;
import com.vidyapath.demo.responseDTO.StudentResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class StudentService
{
    private final StudentRepository studentRepository;

    public StudentResponseDTO registerStudent(StudentRequestDTO request) {

        if (studentRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Student student = Student.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .studentClass(request.getStudentClass())
                .build();

        Student saved = studentRepository.save(student);

        return StudentResponseDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .studentClass(saved.getStudentClass())
                .build();
    }

    public String login(String email, String password) {

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (!student.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return "Student Login Successful";
    }

}

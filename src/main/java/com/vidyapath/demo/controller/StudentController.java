package com.vidyapath.demo.controller;

import com.vidyapath.demo.requestDTO.StudentRequestDTO;
import com.vidyapath.demo.responseDTO.StudentResponseDTO;
import com.vidyapath.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@CrossOrigin(origins = {"${cross.origin.value}", "${cross.origin.localhost.value}"},allowCredentials = "true")
public class StudentController
{
    private final StudentService studentService;

    @PostMapping("/register")
    public StudentResponseDTO register(@RequestBody StudentRequestDTO request) {
        return studentService.registerStudent(request);
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password) {
        return studentService.login(email, password);
    }

}

package com.vidyapath.demo.requestDTO;

import lombok.Data;

@Data
public class StudentRequestDTO
{
    private String name;
    private String email;
    private String password;
    private String studentClass;
}

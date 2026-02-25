package com.vidyapath.demo.responseDTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentResponseDTO
{
    private Long id;
    private String name;
    private String email;
    private String studentClass;
}

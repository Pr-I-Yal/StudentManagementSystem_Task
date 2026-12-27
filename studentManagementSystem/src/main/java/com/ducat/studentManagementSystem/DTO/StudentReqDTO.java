package com.ducat.studentManagementSystem.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentReqDTO {
    private String name;
    private Long studentId;
    private String password;
}

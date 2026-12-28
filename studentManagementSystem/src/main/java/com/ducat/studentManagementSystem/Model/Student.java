package com.ducat.studentManagementSystem.Model;

import java.time.Instant;

import jakarta.validation.constraints.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString

public class Student {


    private String name;


    private Long studentId;


    private String password;

    private Instant createdAt;
    private Instant updatedAt;

    private Boolean isDeleted;
}

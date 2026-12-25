package com.ducat.studentManagementSystem.Model;

import java.time.Instant;

public class Student {
    private String name;
    private Long studentId;
    private String password;

    private Instant createdAt;
    private Instant updatedAt;

    private Boolean isDeleted;
}

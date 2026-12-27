package com.ducat.studentManagementSystem.Repository;

import java.util.Optional;

import com.ducat.studentManagementSystem.Model.Student;

public interface StudentRepo {
    public Student saveStudent(Student student);
    public Optional<Student> getStudentById(Long studentId);
}

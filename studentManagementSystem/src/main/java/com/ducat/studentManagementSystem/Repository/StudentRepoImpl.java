package com.ducat.studentManagementSystem.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.ducat.studentManagementSystem.Model.Student;

@Repository
public class StudentRepoImpl implements StudentRepo {
    private final List<Student> studentList;

    public StudentRepoImpl() {
        this.studentList = new ArrayList<>();
    }

    @Override
    public Student saveStudent(Student student) {
        studentList.add(student);
        return student;
    }

    @Override
    public Optional<Student> getStudentById(Long studentId){
        for (Student student : studentList){
            if(student.getStudentId().equals(studentId)){
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }
}

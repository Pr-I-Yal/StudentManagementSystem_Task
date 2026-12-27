package com.ducat.studentManagementSystem.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ducat.studentManagementSystem.DTO.StudentReqDTO;
import com.ducat.studentManagementSystem.DTO.StudentResDTO;
import com.ducat.studentManagementSystem.Model.Student;
import com.ducat.studentManagementSystem.Repository.StudentRepo;

@Service
public class AuthServiceImpl implements AuthService {
    private final StudentRepo studentRepo;

    public AuthServiceImpl(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @Override
    public ResponseEntity<Map<String, Object>> saveStudentToDB(StudentReqDTO studentReqDTO) {

        Student filledStudentObj = convertToStudent(studentReqDTO);
        Student savedStudent = studentRepo.saveStudent(filledStudentObj);

        StudentResDTO studentResDTO = convertToStudentResDTO(savedStudent);

        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("Student Details saved successfully", studentResDTO);

        HttpStatus statusCode = HttpStatus.CREATED;
        ResponseEntity<Map<String, Object>> responseEntity = new ResponseEntity<>(responseBody, statusCode);
        return responseEntity;
    }

    @Override
    public ResponseEntity<Map<String, Object>> authenticateStudent(StudentReqDTO studentReqDTO) {
        Long studentId = studentReqDTO.getStudentId();
        String name = studentReqDTO.getName();
        String password = studentReqDTO.getPassword();

        Optional<Student> studentOptional = studentRepo.getStudentById(studentId);
        Map<String, Object> responseBody = new HashMap<>();

        if (studentOptional.isEmpty()) {
            responseBody.put("message", "Student not found");
            return new ResponseEntity<>(responseBody, HttpStatus.NOT_FOUND);
        }

        Student student = studentOptional.get();

        if (Objects.equals(student.getName(), name) && Objects.equals(student.getPassword(), password)) {
            StudentResDTO studentResDTO = convertToStudentResDTO(student);

            responseBody.put("Authentication successful", studentResDTO);
            return new ResponseEntity<>(responseBody, HttpStatus.OK);
        }

        responseBody.put("message", "Invalid credentials");
        return new ResponseEntity<>(responseBody, HttpStatus.UNAUTHORIZED);
    }

    public static Student convertToStudent(StudentReqDTO studentReqDTO) {
        Student emptyStudent = new Student();

        emptyStudent.setName(studentReqDTO.getName());
        emptyStudent.setStudentId(studentReqDTO.getStudentId());
        emptyStudent.setPassword(studentReqDTO.getPassword());
        emptyStudent.setIsDeleted(false);

        return emptyStudent;
    }

    public static StudentResDTO convertToStudentResDTO(Student student) {
        StudentResDTO studentResDTO = new StudentResDTO();

        studentResDTO.setName(student.getName());
        studentResDTO.setStudentId(student.getStudentId());
        // studentResDTO.setCreatedAt(student.getCreatedAt());
        // studentResDTO.setUpdatedAt(student.getUpdatedAt());

        return studentResDTO;
    }
}

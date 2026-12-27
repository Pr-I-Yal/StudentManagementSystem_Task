package com.ducat.studentManagementSystem.Service;

import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.ducat.studentManagementSystem.DTO.StudentReqDTO;

public interface AuthService {
    public ResponseEntity<Map<String, Object>> saveStudentToDB(StudentReqDTO studentReqDTO);
    public ResponseEntity<Map<String, Object>> authenticateStudent(StudentReqDTO studentReqDTO);
}

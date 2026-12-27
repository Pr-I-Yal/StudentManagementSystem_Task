package com.ducat.studentManagementSystem.Controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ducat.studentManagementSystem.DTO.StudentReqDTO;
import com.ducat.studentManagementSystem.Service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/stud")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/save")
    public ResponseEntity<Map<String, Object>> saveStudent(@Valid @RequestBody StudentReqDTO studentReqDTO) {
        ResponseEntity<Map<String, Object>> responseEntity = authService.saveStudentToDB(studentReqDTO);
        return responseEntity;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginStudent(@Valid @RequestBody StudentReqDTO studentReqDTO) {
        ResponseEntity<Map<String, Object>> responseEntity = authService.authenticateStudent(studentReqDTO);
        return responseEntity;
    }
}

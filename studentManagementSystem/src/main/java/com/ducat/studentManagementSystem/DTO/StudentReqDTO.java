package com.ducat.studentManagementSystem.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentReqDTO {
    @NotBlank(message = "Name Field is Compulsary")
    @Size(min = 3, max = 9, message = "Your name should be greater than 3 or less than 9")
    private String name;

    @Min(value = 0, message = "Invalid Input")
    @Max(value = 75, message = "Limit Exceeded")
    private Long studentId;

    @NotBlank(message = "Mandatory Field")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", 
             message = "Password should contain 0-9,A-Z,a-z and special characters.")
    private String password;
}

package com.ponraj.lazy_notes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupUserDTO {
    @NotBlank(message = "username cannot be null")
    @Size(min = 6, message = "username cannot be less than 6 characters")
    private String username;
    @NotBlank(message = "password cannot be empty")
    @Size(min = 8, message = "password cannot be less than 8 characters")
    private String password;
    @NotBlank(message = "confirm password cannot be null")
    @Size(min = 8, message = "confirm password cannot be less than 8 characters")
    private String confirmPassword;
}

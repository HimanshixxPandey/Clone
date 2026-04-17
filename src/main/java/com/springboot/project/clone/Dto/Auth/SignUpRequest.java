package com.springboot.project.clone.Dto.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignUpRequest(
        @NotBlank @Email String username,
        @Size(min = 4, max = 13)String name,
        @Size(min = 4, max = 50) String password
) {
}

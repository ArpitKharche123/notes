package edu.j2ee.spring_boot_e3.dto.request;

import jakarta.validation.constraints.Email;

public record UpdateEmailDto(
        @Email(message = "Provide the valid email!")
        String email
) {
}

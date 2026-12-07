package edu.j2ee.spring_boot_e3.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequestDto {
    @NotBlank(message = "name cannot be blank")
    private String name;

    @Min(value = 16,message = "Minimum age must be 16")
    private Integer age;

    @Email(message = "Provide the valid email!")
    private String email;

    @Digits(integer = 10, fraction = 0
            ,message = "Phone number must be 10 digits")
    @Min(value = 1000000000L)
    private Long phone;
}

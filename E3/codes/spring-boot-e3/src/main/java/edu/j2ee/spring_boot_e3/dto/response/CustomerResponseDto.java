package edu.j2ee.spring_boot_e3.dto.response;

import lombok.Data;

@Data
public class CustomerResponseDto {
    private Long id;
    private String name;
    private Integer age;
    private String email;
    private Long phone;
}

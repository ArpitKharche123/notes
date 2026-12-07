package edu.j2ee.spring_boot_e3.service;

import edu.j2ee.spring_boot_e3.dto.request.CustomerRequestDto;
import edu.j2ee.spring_boot_e3.dto.request.UpdateEmailDto;
import edu.j2ee.spring_boot_e3.dto.response.CustomerResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {
    //Business logic plan
    CustomerResponseDto getCustomerById(Long id);

    List<CustomerResponseDto> getAllCustomers();

    CustomerResponseDto findByEmailAndAge(String email, Integer age);

    CustomerResponseDto getLatestCustomer();

    Page<CustomerResponseDto> getCustomers(Pageable pageable);

    CustomerResponseDto saveCustomer
            (CustomerRequestDto customerRequestDto);

    CustomerResponseDto updateCustomer(Long id,
                   CustomerRequestDto customerRequestDto);

    CustomerResponseDto updateEmail(Long id,
                     UpdateEmailDto updateEmailDto);

    void deleteCustomer(Long id);
}

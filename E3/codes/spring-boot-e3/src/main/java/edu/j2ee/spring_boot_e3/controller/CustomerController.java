package edu.j2ee.spring_boot_e3.controller;

import edu.j2ee.spring_boot_e3.dto.request.CustomerRequestDto;
import edu.j2ee.spring_boot_e3.dto.request.UpdateEmailDto;
import edu.j2ee.spring_boot_e3.dto.response.ApiResponseDto;
import edu.j2ee.spring_boot_e3.dto.response.CustomerResponseDto;
import edu.j2ee.spring_boot_e3.dto.response.PagedResponseDto;
import edu.j2ee.spring_boot_e3.service.CustomerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customers")
@AllArgsConstructor
//http://localhost:8080/api/v1/customers
public class CustomerController {

    private CustomerService customerService;

    @GetMapping("/{id}")
    ResponseEntity<?> getCustomerById(
            @PathVariable Long id){
        //Response Body
        ApiResponseDto<CustomerResponseDto> dto
                = ApiResponseDto.of(
                "Customer fetched successfully",
                200,
                customerService.getCustomerById(id)
        );
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    ResponseEntity<?> getAllCustomers(){
        ApiResponseDto<?> dto
                = ApiResponseDto.of(
                "Customers fetched successfully",
                HttpStatus.OK.value(),
                customerService.getAllCustomers()
        );
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/email-and-age")
    ResponseEntity<?> findByEmailAndAge(
            @RequestParam @Email String email,
            @RequestParam Integer age){
        ApiResponseDto<?> dto
                = ApiResponseDto.of(
                        "Customer fetched successfully",
                200,
                customerService.findByEmailAndAge(email, age));
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/latest")
    ResponseEntity<?> getLatestCustomer(){
        ApiResponseDto<CustomerResponseDto> dto
                = ApiResponseDto.of("Customer fetched successfully",
                200,
                customerService.getLatestCustomer()
        );
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/paginated")
    ResponseEntity<?> getCustomers(
            @ParameterObject
            Pageable pageable
    ){
        Page<?> page = customerService.getCustomers(pageable);
        return ResponseEntity.ok(
                PagedResponseDto.of(page)
        );
    }

    @PostMapping
    ResponseEntity<?> saveCustomer
            (@RequestBody @Valid
             CustomerRequestDto customerRequestDto){
        ApiResponseDto<CustomerResponseDto> dto
                = ApiResponseDto.of(
                "Customer created successfully",
                201,
                customerService.saveCustomer(customerRequestDto));

                return ResponseEntity.status(HttpStatus.CREATED)
                .body(dto);
    }

    @PutMapping("/{id}")
    ResponseEntity<?> updateCustomer(
            @PathVariable Long id,
            @RequestBody @Valid CustomerRequestDto customerRequestDto){
        ApiResponseDto<?> dto =
                ApiResponseDto.of("Customer updated successfully",
                200,
                customerService.updateCustomer(id, customerRequestDto));

        return ResponseEntity.ok(dto);
    }

    @PatchMapping("/{id}")
    ResponseEntity<?> updateEmail(
           @PathVariable Long id,
           @RequestBody @Valid UpdateEmailDto updateEmailDto){

        ApiResponseDto<?> dto
                = ApiResponseDto.of("Email updated successfully",
                200,
                customerService.updateEmail(id, updateEmailDto));

        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteCustomer(@PathVariable Long id){
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}

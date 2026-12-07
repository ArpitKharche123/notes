package edu.j2ee.spring_boot_e3.mapper;

import edu.j2ee.spring_boot_e3.dto.request.CustomerRequestDto;
import edu.j2ee.spring_boot_e3.dto.response.CustomerResponseDto;
import edu.j2ee.spring_boot_e3.entities.Customer;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CustomerMapper {
    private ModelMapper modelMapper;

    public Customer toEntity(CustomerRequestDto customerRequestDto) {
        return  modelMapper.map(customerRequestDto, Customer.class);
    }

    public CustomerResponseDto toDto(Customer customer) {
        return  modelMapper.map(customer, CustomerResponseDto.class);
    }

    public void mapToEntity(CustomerRequestDto customerRequestDto
            , Customer customer) {
        modelMapper.map(customerRequestDto, customer);
    }

}

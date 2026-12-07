package edu.j2ee.spring_boot_e3.service.impl;

import edu.j2ee.spring_boot_e3.dto.request.CustomerRequestDto;
import edu.j2ee.spring_boot_e3.dto.request.UpdateEmailDto;
import edu.j2ee.spring_boot_e3.dto.response.CustomerResponseDto;
import edu.j2ee.spring_boot_e3.entities.Customer;
import edu.j2ee.spring_boot_e3.exception.NotFoundException;
import edu.j2ee.spring_boot_e3.mapper.CustomerMapper;
import edu.j2ee.spring_boot_e3.repository.CustomerRepository;
import edu.j2ee.spring_boot_e3.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;
    private CustomerMapper customerMapper;

    @Override
    public CustomerResponseDto getCustomerById(Long id) {
        Customer customer
                = customerRepository.findById(id)
                .orElseThrow(
              () -> new NotFoundException("Customer not found with id: " + id)
                );

        return customerMapper.toDto(customer);
    }

    @Override
    public List<CustomerResponseDto> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();

        return customers.stream()
                .map(customerMapper::toDto)
                .toList();
    }

    @Override
    public CustomerResponseDto findByEmailAndAge(
            String email, Integer age) {
        Customer customer
                = customerRepository
                .findByEmailAndAge(email, age)
                .orElseThrow(() -> new NotFoundException(
                  "Customer not found for the given mail and age")
                );
        return customerMapper.toDto(customer);
    }

    @Override
    public CustomerResponseDto getLatestCustomer() {
        Customer customer
                = customerRepository.getLatestCustomer()
                .orElseThrow(() ->
                        new NotFoundException("Customer not found")
                );
        return customerMapper.toDto(customer);
    }

    @Override
    public Page<CustomerResponseDto> getCustomers(Pageable pageable) {
        Page<Customer> page = customerRepository.findAll(pageable);
        return page.map(customerMapper::toDto);
    }

    @Override
    public CustomerResponseDto saveCustomer(
            CustomerRequestDto customerRequestDto) {

        Customer c = customerMapper.toEntity(customerRequestDto);

        Customer savedCustomer = customerRepository.save(c);

        return customerMapper.toDto(savedCustomer);
    }

    @Override
    @Transactional
    public CustomerResponseDto updateCustomer(
            Long id, CustomerRequestDto customerRequestDto) {
        Customer customer
                = customerRepository.findById(id)
                .orElseThrow(
         () -> new NotFoundException("Customer not found with id: " + id)
                );
        customerMapper.mapToEntity(customerRequestDto, customer);
    //or
//          customer.setName(customerRequestDto.getName());
//          customer.setAge(customerRequestDto.getAge());
//          customer.setEmail(customerRequestDto.getEmail());
//          customer.setPhone(customerRequestDto.getPhone());

        return customerMapper.toDto(customer);
    }

    @Override
    @Transactional
    public CustomerResponseDto updateEmail(Long id,
                  UpdateEmailDto updateEmailDto) {
        Customer customer
                = customerRepository.findById(id)
                .orElseThrow(
          () -> new NotFoundException("Customer not found with id: " + id)
                );

        customer.setEmail(updateEmailDto.email());

        return customerMapper.toDto(customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        Customer customer
                = customerRepository.findById(id)
                .orElseThrow(
                        () -> new NotFoundException(
                                "Customer not found with id: " + id)
                );

        customerRepository.delete(customer);
        //or
        //customerRepository.deleteById(id);
    }
}

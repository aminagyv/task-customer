package com.example.mscustomer.service;

import com.example.mscustomer.client.CustomerClient;
import com.example.mscustomer.dto.CustomerRequestDto;
import com.example.mscustomer.dto.CustomerResponseDto;
import com.example.mscustomer.mapper.CustomerMapper;
import com.example.mscustomer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerClient customerClient;

    public void save(CustomerRequestDto dto) {

        var customerEntity= CustomerMapper.mapCustomerDtoCustomerEntity(dto);
        customerRepository.save(customerEntity);
    }

    public CustomerResponseDto getCustomerById(Long id) {
//        var customerEntity=customerRepository.getById(id);
//        var response=new CustomerResponseDto();
//        response.setName(customerEntity.getName());
//        response.setEmail(customerEntity.getEmail());
//        response.setPassword(customerEntity.getPassword());
//        response.setPhoneNumber(customerEntity.getPhoneNumber());
//        response.setStatus(customerEntity.getStatus());
//        response.setCreatedAt(customerEntity.getCreatedAt());
//        response.setUpdatedAt(customerEntity.getUpdatedAt());
//        return  response;
       return customerClient.test(id);
    }

    public void updateCustomerById(CustomerRequestDto dto, Long id) {
        var customerEntity=customerRepository.getById(id);
        customerEntity.setName(dto.getName());
        customerEntity.setEmail(dto.getEmail());
        customerEntity.setPassword(dto.getPassword());
        customerEntity.setPhoneNumber(dto.getPhoneNumber());
        customerRepository.save(customerEntity);
    }

    public void deleteCustomerById(Long id) {
        var customerEntity=customerRepository.getById(id);
        customerRepository.deleteById(customerEntity.getId());
    }
}

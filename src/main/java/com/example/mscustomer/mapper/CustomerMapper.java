package com.example.mscustomer.mapper;

import com.example.mscustomer.dto.CustomerRequestDto;
import com.example.mscustomer.entity.CustomerEntity;

import java.time.LocalDateTime;

public class CustomerMapper {
    public static CustomerEntity mapCustomerDtoCustomerEntity(CustomerRequestDto dto){

        CustomerEntity customerEntity = new CustomerEntity();
        customerEntity.setName(dto.getName());
        customerEntity.setEmail(dto.getEmail());
        customerEntity.setPassword(dto.getPassword());
        customerEntity.setStatus("ACTIVE");
        customerEntity.setPhoneNumber(dto.getPhoneNumber());
        customerEntity.setCreatedAt(LocalDateTime.now());
        customerEntity.setUpdatedAt(LocalDateTime.now());
        return customerEntity;
    }

}

package com.example.mscustomer.service;

import com.example.mscustomer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CustomerUtilClass {
 private final CustomerRepository customerRepository;
    public void runEvery10Seconds(){
        long count=customerRepository.count();
        System.out.println("Customer Count: "+count);
    }
}

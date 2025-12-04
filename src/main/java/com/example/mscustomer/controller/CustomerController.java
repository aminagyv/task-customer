package com.example.mscustomer.controller;

import com.example.mscustomer.dto.CustomerRequestDto;
import com.example.mscustomer.dto.CustomerResponseDto;
import com.example.mscustomer.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Data
@RequiredArgsConstructor
@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveCustomer(@RequestBody CustomerRequestDto customerRequestDto){
        customerService.save(customerRequestDto);
    }


    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CustomerResponseDto getCustomerById(@PathVariable Long id){
        return customerService.getCustomerById(id);
    }


    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public void updateCustomerById(@RequestBody CustomerRequestDto customerRequestDto,
                                   @PathVariable Long id){
        customerService.updateCustomerById(customerRequestDto,id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomerById(@PathVariable Long id){
        customerService.deleteCustomerById(id);
    }
}

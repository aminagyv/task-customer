package com.example.mscustomer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CustomerRequestDto {

    private String name;
    private String email;
    private String password;
    private String phoneNumber;

}

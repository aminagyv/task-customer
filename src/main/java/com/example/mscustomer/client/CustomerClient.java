package com.example.mscustomer.client;

import com.example.mscustomer.dto.CustomerResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "testFeignClients",
        url= "http://localhost:8080"
)
@RequestMapping("/v2/test")
public interface CustomerClient {
    @GetMapping("/{id}")
    CustomerResponseDto test(@PathVariable Long id);
}

//deyisiklik
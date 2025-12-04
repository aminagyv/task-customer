package com.example.mscustomer.scheduler;

import com.example.mscustomer.repository.CustomerRepository;
import com.example.mscustomer.service.CustomerUtilClass;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final CustomerUtilClass  customerUtilClass;

    @Scheduled(fixedRate = 10000)
    public void runEvery10Seconds(){
customerUtilClass.runEvery10Seconds();
    }
}

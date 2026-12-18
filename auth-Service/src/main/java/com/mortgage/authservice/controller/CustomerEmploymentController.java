package com.mortgage.authservice.controller;


import com.mortgage.authservice.dto.CustomerEmploymentRequest;
import com.mortgage.authservice.service.CustomerEmploymentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customer")
public class CustomerEmploymentController {


    private CustomerEmploymentService customerEmploymentService;

    public CustomerEmploymentController(CustomerEmploymentService customerEmploymentService) {
        this.customerEmploymentService = customerEmploymentService;
    }

    @PostMapping("/employment")
    public ResponseEntity<CustomerEmploymentRequest> addEmployment(
            @RequestParam UUID userId,
            @RequestBody CustomerEmploymentRequest request) {

        CustomerEmploymentRequest response = customerEmploymentService.addEmployment(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

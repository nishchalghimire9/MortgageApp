package com.mortgage.authservice.controller;


import com.mortgage.authservice.dto.CustomerProfileRequest;
import com.mortgage.authservice.service.CustomerProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer")
public class CustomerProfile {


    @Autowired
    private CustomerProfileService customerProfileService;

    @PostMapping("/profile")
//    @PreAuthorize("hasRole('GENERAL_USER')")
    public ResponseEntity<CustomerProfileRequest> createCustomerProfile(@RequestBody CustomerProfileRequest request) {
        // Implementation for creating customer profile
        CustomerProfileRequest customerProfileRequest = customerProfileService.createCustomerProfile(request);
        return new ResponseEntity<>(customerProfileRequest, HttpStatus.OK);
    }

}

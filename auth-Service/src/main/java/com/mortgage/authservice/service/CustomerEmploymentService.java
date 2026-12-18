package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.CustomerEmploymentRequest;

import java.util.UUID;



public interface CustomerEmploymentService {

    CustomerEmploymentRequest addEmployment(UUID userId, CustomerEmploymentRequest request);

}

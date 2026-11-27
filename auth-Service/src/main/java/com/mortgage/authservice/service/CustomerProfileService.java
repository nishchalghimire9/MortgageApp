package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.CustomerProfileRequest;
import org.springframework.stereotype.Service;


public interface CustomerProfileService {

    public CustomerProfileRequest createCustomerProfile(CustomerProfileRequest request);

}

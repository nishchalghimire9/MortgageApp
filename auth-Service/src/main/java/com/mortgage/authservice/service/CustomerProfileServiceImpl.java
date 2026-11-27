package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.CustomerProfileRequest;
import com.mortgage.authservice.entity.CustomerProfile;
import com.mortgage.authservice.mapper.CustomerProfileMapper;
import com.mortgage.authservice.repository.CustomerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerProfileServiceImpl implements CustomerProfileService {

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    @Override
    public CustomerProfileRequest createCustomerProfile(CustomerProfileRequest request) {
        // Implementation for creating customer profile

        CustomerProfile customerProfile = CustomerProfileMapper.toCustomerProfile(request);
        customerProfileRepository.save(customerProfile);

        return CustomerProfileMapper.toCustomerProfileRequest(customerProfile);
    }
}

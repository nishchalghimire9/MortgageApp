package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.CustomerProfileRequest;
import com.mortgage.authservice.entity.CustomerProfile;
import com.mortgage.authservice.mapper.CustomerProfileMapper;
import com.mortgage.authservice.repository.CustomerProfileRepository;
import com.mortgage.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerProfileServiceImpl implements CustomerProfileService {

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public CustomerProfileRequest createCustomerProfile(CustomerProfileRequest request) {
        if (request.getUserId() == null || !userRepository.existsById(request.getUserId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User ID is not available");
        }
        if (customerProfileRepository.existsByUserId(request.getUserId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Profile is already created");
        }

        CustomerProfile customerProfile = CustomerProfileMapper.toCustomerProfile(request);
        customerProfileRepository.save(customerProfile);

        return CustomerProfileMapper.toCustomerProfileRequest(customerProfile);
    }
}

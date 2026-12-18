package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.CustomerEmploymentRequest;
import com.mortgage.authservice.entity.CustomerEmployment;
import com.mortgage.authservice.entity.CustomerProfile;
import com.mortgage.authservice.mapper.CustomerEmploymentMapper;
import com.mortgage.authservice.repository.CustomerEmploymentRepository;
import com.mortgage.authservice.repository.CustomerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class customerEmpServiceImpl implements CustomerEmploymentService {

    @Autowired
    private CustomerEmploymentRepository customerEmploymentRepository;

    @Autowired
    private CustomerProfileRepository customerProfileRepository;
    @Override
    public CustomerEmploymentRequest addEmployment(UUID userId, CustomerEmploymentRequest request) {
        CustomerProfile customerProfile = customerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer profile not found for user ID: " + userId
                ));

        CustomerEmployment customerEmployment = CustomerEmploymentMapper.toEmployment(request);
        customerEmployment.setCustomerProfile(customerProfile);

        customerEmploymentRepository.save(customerEmployment);

        return CustomerEmploymentMapper.toEmploymentRequest(customerEmployment);
    }
}

package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.CustomerAddressRequest;
import com.mortgage.authservice.entity.Address;
import com.mortgage.authservice.entity.CustomerProfile;
import com.mortgage.authservice.mapper.CustomerAddressMapper;
import com.mortgage.authservice.repository.AddressRepository;
import com.mortgage.authservice.repository.CustomerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;
@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    @Override
    public CustomerAddressRequest createAddress(UUID userId, CustomerAddressRequest request) {
        CustomerProfile customerProfile = customerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer profile not found for user ID: " + userId
                ));

        Address address = CustomerAddressMapper.toAddress(request);
        if (addressRepository.existsByCustomerProfile_UserIdAndStreetAddressIgnoreCaseAndStateIgnoreCase(
                userId,
                address.getStreetAddress(),
                address.getState()
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An address with this street address and state already exists"
            );
        }
        if (addressRepository.countByCustomerProfile_UserId(userId) >= 2) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A user cannot have more than two addresses"
            );
        }

        address.setCustomerProfile(customerProfile);
        Address savedAddress = addressRepository.save(address);
        return CustomerAddressMapper.toCustomerAddressRequest(savedAddress);
    }
}

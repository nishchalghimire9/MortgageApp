package com.mortgage.authservice.mapper;


import com.mortgage.authservice.dto.CustomerProfileRequest;
import com.mortgage.authservice.entity.CustomerProfile;

public class CustomerProfileMapper {
// DTO to entity mapping
    public static CustomerProfile toCustomerProfile(CustomerProfileRequest customerProfileRequest) {

        CustomerProfile customerProfile1 = new CustomerProfile();
        customerProfile1.setUserId(customerProfileRequest.getUserId());
        customerProfile1.setFirstName(customerProfileRequest.getFirstName());
        customerProfile1.setLastName(customerProfileRequest.getLastName());
        customerProfile1.setDateOfBirth(customerProfileRequest.getDateOfBirth());
        customerProfile1.setPhone(customerProfileRequest.getPhone());
        return customerProfile1;

    }
    //Entity to dto mapping

    public static CustomerProfileRequest toCustomerProfileRequest(CustomerProfile customerProfile) {
        CustomerProfileRequest customerProfileRequest = new CustomerProfileRequest();
        customerProfileRequest.setUserId(customerProfile.getUserId());
        customerProfileRequest.setFirstName(customerProfile.getFirstName());
        customerProfileRequest.setLastName(customerProfile.getLastName());
        customerProfileRequest.setDateOfBirth(customerProfile.getDateOfBirth());
        customerProfileRequest.setPhone(customerProfile.getPhone());
        return customerProfileRequest;
    }

}


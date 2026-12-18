package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.CustomerAddressRequest;

import java.util.UUID;

public interface AddressService  {

    CustomerAddressRequest createAddress(UUID userId, CustomerAddressRequest request);


}

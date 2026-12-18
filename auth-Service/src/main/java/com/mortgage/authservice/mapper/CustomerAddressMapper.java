package com.mortgage.authservice.mapper;

import com.mortgage.authservice.dto.CustomerAddressRequest;
import com.mortgage.authservice.entity.Address;

public class CustomerAddressMapper {

    //DTO to entity
   public static Address toAddress(CustomerAddressRequest customerAddressRequest){
       Address address = new Address();
//    address.setCustomerProfile(profile);
       address.setStreetAddress(customerAddressRequest.getStreetAddress());
       address.setCity(customerAddressRequest.getCity());
       address.setState(customerAddressRequest.getState());
       address.setZipCode(customerAddressRequest.getZipCode());
       address.setCountry(customerAddressRequest.getCountry());
       return address;
   }

   // Entity to dto

    public static CustomerAddressRequest toCustomerAddressRequest(Address address){
        CustomerAddressRequest request = new CustomerAddressRequest();

        request.setStreetAddress(address.getStreetAddress());
        request.setCity(address.getCity());
        request.setState(address.getState());
        request.setZipCode(address.getZipCode());
        request.setCountry(address.getCountry());
        return request;
    }
}

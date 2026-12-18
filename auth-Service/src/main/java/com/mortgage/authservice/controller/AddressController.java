package com.mortgage.authservice.controller;

import com.mortgage.authservice.dto.CustomerAddressRequest;
import com.mortgage.authservice.service.AddressService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
public class AddressController {


    private final AddressService addressService ;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }


    @PostMapping("/addresses")
    public ResponseEntity<CustomerAddressRequest> createAddress(
            @RequestParam UUID userId,
            @RequestBody CustomerAddressRequest request
    ) {

        CustomerAddressRequest response = addressService.createAddress(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
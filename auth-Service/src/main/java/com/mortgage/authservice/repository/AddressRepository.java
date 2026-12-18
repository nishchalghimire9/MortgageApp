package com.mortgage.authservice.repository;

import com.mortgage.authservice.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AddressRepository extends JpaRepository<Address, UUID> {
    long countByCustomerProfile_UserId(UUID userId);
    boolean existsByCustomerProfile_UserIdAndStreetAddressIgnoreCaseAndStateIgnoreCase(
            UUID userId,
            String streetAddress,
            String state
    );
}

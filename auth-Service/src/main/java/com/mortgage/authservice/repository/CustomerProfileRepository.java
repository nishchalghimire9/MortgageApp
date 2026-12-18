package com.mortgage.authservice.repository;

import com.mortgage.authservice.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, UUID> {
    boolean existsByUserId(UUID userId);
    Optional<CustomerProfile> findByUserId(UUID userId);
}

package com.mortgage.authservice.repository;

import com.mortgage.authservice.entity.CustomerEmployment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerEmploymentRepository extends JpaRepository<CustomerEmployment, UUID> {
}

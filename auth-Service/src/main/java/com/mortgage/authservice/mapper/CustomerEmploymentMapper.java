package com.mortgage.authservice.mapper;


import com.mortgage.authservice.dto.CustomerEmploymentRequest;
import com.mortgage.authservice.entity.CustomerEmployment;

public class CustomerEmploymentMapper {

   // dto to entity mapping
    public static CustomerEmployment toEmployment(CustomerEmploymentRequest customerEmploymentRequest) {
        CustomerEmployment customerEmployment = new CustomerEmployment();
        customerEmployment.setEmployerName(customerEmploymentRequest.getEmployerName());
        customerEmployment.setJobTitle(customerEmploymentRequest.getJobTitle());
        customerEmployment.setEmploymentType(customerEmploymentRequest.getEmploymentType());
        customerEmployment.setStartDate(customerEmploymentRequest.getStartDate());

        return customerEmployment;
    }

//    entity to dto
    public static CustomerEmploymentRequest toEmploymentRequest(CustomerEmployment customerEmployment) {
        CustomerEmploymentRequest customerEmploymentRequest = new CustomerEmploymentRequest();
        customerEmploymentRequest.setEmployerName(customerEmployment.getEmployerName());
        customerEmploymentRequest.setJobTitle(customerEmployment.getJobTitle());
        customerEmploymentRequest.setEmploymentType(customerEmployment.getEmploymentType());
        customerEmploymentRequest.setStartDate(customerEmployment.getStartDate());
        return customerEmploymentRequest;
    }

}
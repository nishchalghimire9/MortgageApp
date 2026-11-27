package com.mortgage.authservice.dto;



import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CustomerProfileRequest {

    private UUID userId;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String phone;



}



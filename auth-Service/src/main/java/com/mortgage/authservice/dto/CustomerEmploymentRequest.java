package com.mortgage.authservice.dto;



import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerEmploymentRequest {


    private String employerName;
    private String jobTitle;
    private String employmentType;
    private LocalDate startDate;
}

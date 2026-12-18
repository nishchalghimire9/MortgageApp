package com.mortgage.authservice.entity;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "customer_employment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerEmployment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "employment_id", updatable = false, nullable = false)
    private UUID employmentId;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerProfile customerProfile;

    @Column(name = "employer_name", nullable = false, length = 255)
    private String employerName;

    @Column(name = "job_title", length = 150)
    private String jobTitle;

    @Column(name = "employment_type", length = 50)
    private String employmentType;

    @Column(name = "start_date")
    private LocalDate startDate;
}


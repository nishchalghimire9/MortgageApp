package com.mortgage.authservice.dto;

import com.mortgage.authservice.entity.RoleName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    private List<RoleName> roleName;
    private String description;
}

package com.mortgage.authservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UserDTO {

    private String email;
    private String password;
    private Set<Role> roles;

}

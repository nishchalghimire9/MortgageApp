package com.mortgage.authservice.mapper;

import com.mortgage.authservice.dto.Role;
import com.mortgage.authservice.dto.UserDTO;
import com.mortgage.authservice.entity.RoleName;
import com.mortgage.authservice.entity.UserEntity;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserEntity toUserEntity(UserDTO userDTO) {
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(userDTO.getEmail());

        Set<RoleName> roleNames = new LinkedHashSet<>();
        if (userDTO.getRoles() != null) {
            for (Role dtoRole : userDTO.getRoles()) {
                if (dtoRole != null && dtoRole.getRoleName() != null) {
                    roleNames.addAll(dtoRole.getRoleName());
                }
            }
        }

        userEntity.setRoles(roleNames.stream()
                .filter(roleName -> roleName != null)
                .map(roleName -> roleName.name())
                .collect(Collectors.joining(",")));
        return userEntity;
    }
}

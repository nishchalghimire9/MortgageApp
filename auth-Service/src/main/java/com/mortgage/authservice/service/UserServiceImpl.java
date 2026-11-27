package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.UserDTO;
import com.mortgage.authservice.entity.Role;
import com.mortgage.authservice.entity.RoleName;
import com.mortgage.authservice.entity.UserEntity;
import com.mortgage.authservice.entity.UserRole;
import com.mortgage.authservice.mapper.UserMapper;
import com.mortgage.authservice.repository.RoleRepository;
import com.mortgage.authservice.repository.UserRoleRepository;
import com.mortgage.authservice.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            UserRoleRepository userRoleRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void createUser(UserDTO userDTO) {
        String encodedPassword = passwordEncoder.encode(userDTO.getPassword());
        UserEntity userEntity = UserMapper.toUserEntity(userDTO);
        userEntity.setPasswordHash(encodedPassword);
        UserEntity savedUser = userRepository.save(userEntity);

        Map<RoleName, String> requestedRoles = new LinkedHashMap<>();
        if (userDTO.getRoles() != null) {
            userDTO.getRoles().stream()
                    .filter(dtoRole -> dtoRole != null && dtoRole.getRoleName() != null)
                    .forEach(dtoRole -> dtoRole.getRoleName().stream()
                            .filter(roleName -> roleName != null)
                            .forEach(roleName -> requestedRoles.putIfAbsent(roleName, dtoRole.getDescription())));
        }

        String roleIds = requestedRoles.entrySet().stream()
                .map(entry -> findOrCreateRole(entry.getKey(), entry.getValue()))
                .map(role -> role.getRoleId())
                .map(roleId -> roleId.toString())
                .collect(Collectors.joining(","));

        UserRole userRole = new UserRole();
        userRole.setUser(savedUser);
        userRole.setRoleIds(roleIds);
        userRoleRepository.save(userRole);
    }

    private Role findOrCreateRole(RoleName roleName, String description) {
        return roleRepository.findByRoleName(roleName)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setRoleName(roleName);
                    role.setDescription(description);
                    return roleRepository.save(role);
                });
    }
}

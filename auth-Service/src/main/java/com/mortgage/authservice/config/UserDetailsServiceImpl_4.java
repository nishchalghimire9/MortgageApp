package com.mortgage.authservice.config;

import com.mortgage.authservice.entity.UserEntity;
import com.mortgage.authservice.entity.Role;
import com.mortgage.authservice.entity.UserRole;
import com.mortgage.authservice.repository.RoleRepository;
import com.mortgage.authservice.repository.UserRepository;
import com.mortgage.authservice.repository.UserRoleRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class UserDetailsServiceImpl_4 implements UserDetailsService {

    private  final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final RoleRepository roleRepository;

    public UserDetailsServiceImpl_4(
            UserRepository userRepository,
            UserRoleRepository userRoleRepository,
            RoleRepository roleRepository
    ) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        Set<SimpleGrantedAuthority> authorities = new LinkedHashSet<>();
        if (userEntity.getRoles() != null && !userEntity.getRoles().isBlank()) {
            Arrays.stream(userEntity.getRoles().split(","))
                    .map(String::trim)
                    .filter(role -> !role.isEmpty())
                    .map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
                    .map(SimpleGrantedAuthority::new)
                    .forEach(authorities::add);
        }

        userRoleRepository.findByUser_UserId(userEntity.getUserId())
                .map(userRole -> userRole.getRoleIds())
                .filter(roleIds -> roleIds != null && !roleIds.isBlank())
                .ifPresent(roleIds -> {
                    var ids = Arrays.stream(roleIds.split(","))
                            .map(roleId -> roleId.trim())
                            .filter(roleId -> !roleId.isEmpty())
                            .map(roleId -> UUID.fromString(roleId))
                            .toList();
                    roleRepository.findAllById(ids).stream()
                            .map(role -> role.getRoleName())
                            .map(roleName -> "ROLE_" + roleName.name())
                            .map(roleName -> new SimpleGrantedAuthority(roleName))
                            .forEach(authority -> authorities.add(authority));
                });

        return User.withUsername(userEntity.getEmail())
                .password(userEntity.getPasswordHash())
                .authorities(authorities)
                .disabled(!userEntity.isEnabled())
                .accountLocked(userEntity.isAccountLocked())
                .build();
    }
}

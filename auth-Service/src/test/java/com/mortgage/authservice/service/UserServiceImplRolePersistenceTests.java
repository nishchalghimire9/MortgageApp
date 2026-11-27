package com.mortgage.authservice.service;

import com.mortgage.authservice.dto.UserDTO;
import com.mortgage.authservice.entity.Role;
import com.mortgage.authservice.entity.RoleName;
import com.mortgage.authservice.entity.UserEntity;
import com.mortgage.authservice.entity.UserRole;
import com.mortgage.authservice.repository.RoleRepository;
import com.mortgage.authservice.repository.UserRepository;
import com.mortgage.authservice.repository.UserRoleRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceImplRolePersistenceTests {

    @Test
    void registrationReusesExistingRoleId() {
        UserRepository userRepository = mock(UserRepository.class);
        RoleRepository roleRepository = mock(RoleRepository.class);
        UserRoleRepository userRoleRepository = mock(UserRoleRepository.class);
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);

        UUID userId = UUID.randomUUID();
        UUID customerRoleId = UUID.randomUUID();
        when(userRepository.save(any(UserEntity.class))).thenAnswer(invocation -> {
            UserEntity user = invocation.getArgument(0);
            user.setUserId(userId);
            return user;
        });
        when(passwordEncoder.encode("password")).thenReturn("encoded");

        Role existingCustomerRole = new Role();
        existingCustomerRole.setRoleId(customerRoleId);
        existingCustomerRole.setRoleName(RoleName.GENERAL_USER);
        when(roleRepository.findByRoleName(RoleName.GENERAL_USER))
                .thenReturn(Optional.of(existingCustomerRole));

        UserDTO userDTO = new UserDTO();
        userDTO.setEmail("customer@example.com");
        userDTO.setPassword("password");
        userDTO.setRoles(Set.of(new com.mortgage.authservice.dto.Role(
                List.of(RoleName.GENERAL_USER),
                "General User"
        )));

        UserServiceImpl service = new UserServiceImpl(
                userRepository,
                roleRepository,
                userRoleRepository,
                passwordEncoder
        );
        service.createUser(userDTO);

        verify(roleRepository, never()).save(any(Role.class));
        verify(userRoleRepository).save(argThat(userRole ->
                userRole.getUser().getUserId().equals(userId)
                        && userRole.getRoleIds().equals(customerRoleId.toString())
        ));
        verify(userRepository).save(argThat(user -> user.getRoles().equals("CUSTOMER")));
    }
}

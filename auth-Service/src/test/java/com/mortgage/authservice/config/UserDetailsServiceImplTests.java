package com.mortgage.authservice.config;

import com.mortgage.authservice.entity.UserEntity;
import com.mortgage.authservice.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UserDetailsServiceImplTests {

    @Test
    void loadsAllCommaSeparatedRolesAsAuthorities() {
        UserRepository userRepository = mock(UserRepository.class);
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail("user@example.com");
        userEntity.setPasswordHash("encoded-password");
        userEntity.setRoles("ADMIN, LOAN_OFFICER,ROLE_CLIENT");
        when(userRepository.findByEmail("user@example.com")).thenReturn(Optional.of(userEntity));

        UserDetails user = new UserDetailsServiceImpl_4(userRepository)
                .loadUserByUsername("user@example.com");

        Set<String> authorities = user.getAuthorities().stream()
                .map(authority -> authority.getAuthority())
                .collect(Collectors.toSet());
        assertEquals(Set.of("ROLE_ADMIN", "ROLE_LOAN_OFFICER", "ROLE_CLIENT"), authorities);
    }
}

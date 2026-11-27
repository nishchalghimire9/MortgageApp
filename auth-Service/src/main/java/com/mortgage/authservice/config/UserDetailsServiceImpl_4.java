package com.mortgage.authservice.config;

import com.mortgage.authservice.entity.UserEntity;
import com.mortgage.authservice.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class UserDetailsServiceImpl_4 implements UserDetailsService {

    private  final UserRepository userRepository;

    public UserDetailsServiceImpl_4(UserRepository userRepository) {
        this.userRepository = userRepository;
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

        return User.withUsername(userEntity.getEmail())
                .password(userEntity.getPasswordHash())
                .authorities(authorities)
                .disabled(!userEntity.isEnabled())
                .accountLocked(userEntity.isAccountLocked())
                .build();
    }
}

package com.mortgage.authservice.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;



// this one i created when i implement spring security it is required to bypass the authentication
// but after i create jwt token i comment it. i leave as it becasue i might need in future for reference.
@Configuration
@EnableWebSecurity
public class SecurityConfig {

  /*  @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .anyRequest().authenticated()
                )

                .httpBasic(basic -> {});

        return http.build();
    }*/
}

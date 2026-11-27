package com.mortgage.authservice.controller;

import com.mortgage.authservice.dto.LoginRequest;
import com.mortgage.authservice.dto.LoginResponse;
import com.mortgage.authservice.jwt.JwtUtils_1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/login")
public class Login {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils_1 jwtUtils;

    @PostMapping
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        // Implementation for user authentication
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();// user details come form here
            String jwt = jwtUtils.generateTokenFromUsername(userDetails);
            List<String> roles = userDetails.getAuthorities().stream().map(authority -> authority.getAuthority()).collect(Collectors.toList());
            LoginResponse response = new LoginResponse(userDetails.getUsername(), jwt, roles);
            return ResponseEntity.ok(response);


        } catch (AuthenticationException e) {
            Map<String, Object> map = new HashMap<>();
            map.put("message", "Invalid credentials");
            map.put("status", false);
            map.put("statusCode", 401);
            return new ResponseEntity<>(map, HttpStatus.UNAUTHORIZED);
        }
    }
}




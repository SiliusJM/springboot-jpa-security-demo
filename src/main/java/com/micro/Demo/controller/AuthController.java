package com.micro.Demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import com.micro.Demo.service.JwtProvider;
import com.micro.Demo.service.dto.ApiResponse;
import com.micro.Demo.service.dto.LoginDto;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtProvider jwtProvider;

    public AuthController(AuthenticationManager authManager, JwtProvider jwtProvider) {
        this.authManager = authManager;
        this.jwtProvider = jwtProvider;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginDto dto) {
        try {
            var authToken = new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword());
            var authentication = authManager.authenticate(authToken);
            String token = jwtProvider.generateToken(
                    (org.springframework.security.core.userdetails.UserDetails) authentication.getPrincipal());
            return ResponseEntity.ok(ApiResponse.ok(token));
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.fail("Credenciales erróneas"));
        }
    }
}

package com.micro.Demo.service;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.micro.Demo.service.impl.UserDetailsServiceImpl;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;
    private final UserDetailsServiceImpl userDetailsService;
    private final JwtAuthEntryPoint unauthorizedHandler;

    public JwtAuthFilter(JwtProvider jwtProvider, 
                         UserDetailsServiceImpl userDetailsService,
                         JwtAuthEntryPoint unauthorizedHandler) {
        this.jwtProvider = jwtProvider;
        this.userDetailsService = userDetailsService;
        this.unauthorizedHandler = unauthorizedHandler;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = jwtProvider.resolveToken(request);

            if (token != null) {
                if (jwtProvider.validateToken(token)) {
                    String username = jwtProvider.getUsername(token);
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    SecurityContextHolder.getContext().setAuthentication(jwtProvider.getAuthentication(userDetails));
                } else {
                    // Token inválido o expirado -> devuelve JSON
                    unauthorizedHandler.commence(request, response, 
                        new AuthenticationException("Token inválido o expirado") {});
                    return; // detener filterChain
                }
            }

            filterChain.doFilter(request, response);

        } catch (AuthenticationException ex) {
            unauthorizedHandler.commence(request, response, ex);
        } catch (Exception ex) {
            unauthorizedHandler.commence(request, response, 
                new AuthenticationException(ex.getMessage()) {});
        }
    }
}


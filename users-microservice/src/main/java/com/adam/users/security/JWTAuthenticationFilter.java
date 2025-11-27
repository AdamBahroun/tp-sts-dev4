package com.adam.users.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.adam.users.entities.User;

public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private AuthenticationManager authenticationManager;
    private ObjectMapper objectMapper = new ObjectMapper();
    
    // IMPORTANT: Change this secret in production! Use environment variable
    private static final String SECRET = System.getenv("JWT_SECRET") != null ? 
        System.getenv("JWT_SECRET") : "my-super-secret-key-change-this-in-production-2024";
    
    // Token expiration: 1 day (in milliseconds)
    private static final long EXPIRATION_TIME = 86400000; // 24 * 60 * 60 * 1000

    public JWTAuthenticationFilter(AuthenticationManager authenticationManager) {
        super();
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {

        User user = null;
        try {
            user = objectMapper.readValue(request.getInputStream(), User.class);
        } catch (Exception e) {
            throw new AuthenticationServiceException("Error reading authentication data", e);
        }
        
        if (user == null || user.getUsername() == null || user.getPassword() == null) {
            throw new AuthenticationServiceException("Missing or invalid authentication data");
        }

        return authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
        );
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request,
            HttpServletResponse response, FilterChain chain,
            Authentication authResult) throws IOException, ServletException {

        org.springframework.security.core.userdetails.User springUser =
            (org.springframework.security.core.userdetails.User) authResult.getPrincipal();

        List<String> roles = new ArrayList<>();
        springUser.getAuthorities().forEach(authority -> {
            roles.add(authority.getAuthority());
        });

        // Create JWT token
        String jwt = JWT.create()
            .withSubject(springUser.getUsername())
            .withArrayClaim("roles", roles.toArray(new String[0]))
            .withIssuedAt(new Date())
            .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
            .sign(Algorithm.HMAC256(SECRET));

        // Add token to response header with Bearer prefix
        response.addHeader("Authorization", "Bearer " + jwt);
        
        // Also return token in response body for easier client-side handling
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("token", jwt);
        responseBody.put("username", springUser.getUsername());
        responseBody.put("roles", roles);
        responseBody.put("expiresIn", EXPIRATION_TIME);
        
        objectMapper.writeValue(response.getWriter(), responseBody);
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request,
            HttpServletResponse response, AuthenticationException failed)
            throws IOException, ServletException {
        
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        Map<String, String> error = new HashMap<>();
        error.put("error", "Authentication failed");
        error.put("message", failed.getMessage());
        
        objectMapper.writeValue(response.getWriter(), error);
    }
}
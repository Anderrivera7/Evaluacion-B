package com.example.saborgourmet.controller;

import com.example.saborgourmet.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

record LoginRequest(String username, String password) {}
record LoginResponse(String token) {}

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {
    private final AuthenticationManager authenticationManager;
    @Value("${app.jwt.secret:secretsecretsecretsecretsecret12}")
    private String secret;
    public AuthRestController(AuthenticationManager authenticationManager) { this.authenticationManager = authenticationManager; }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
        try {
            Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
            SecurityContextHolder.getContext().setAuthentication(auth);
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).build();
        }
        String token = new JwtUtil(secret).generate(req.username());
        return ResponseEntity.ok(new LoginResponse(token));
    }
}

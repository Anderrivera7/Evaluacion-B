package com.example.saborgourmet.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    public JwtFilter(JwtUtil jwtUtil) { this.jwtUtil = jwtUtil; }
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        String path = request.getRequestURI();
        if (!path.startsWith("/api") || path.startsWith("/api/auth")) { chain.doFilter(request, response); return; }
        String auth = request.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) { response.setStatus(HttpStatus.UNAUTHORIZED.value()); return; }
        String token = auth.substring(7);
        try { jwtUtil.subject(token); chain.doFilter(request, response); } catch (Exception e) { response.setStatus(HttpStatus.UNAUTHORIZED.value()); }
    }
}

package com.example.saborgourmet.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final Map<String, UserDetails> users = Map.of(
            "admin", User.withUsername("admin").password("{noop}admin").roles("ADMIN").build(),
            "mozo", User.withUsername("mozo").password("{noop}mozo").roles("MOZO").build(),
            "cocinero", User.withUsername("cocinero").password("{noop}cocinero").roles("COCINERO").build(),
            "cajero", User.withUsername("cajero").password("{noop}cajero").roles("CAJERO").build()
    );

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails u = users.get(username);
        if (u == null) throw new UsernameNotFoundException("Usuario no encontrado");
        return u;
    }
}

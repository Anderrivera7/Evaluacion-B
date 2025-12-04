package com.example.saborgourmet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.example.saborgourmet.security.JwtFilter;
import com.example.saborgourmet.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

@Configuration
public class SecurityConfig {
    @Value("${app.jwt.secret:secretsecretsecretsecretsecret12}")
    private String secret;
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/login", "/h2-console/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/**").hasAnyRole("ADMIN", "MOZO", "COCINERO", "CAJERO")
                        .anyRequest().authenticated())
                .headers(h -> h.frameOptions(f -> f.disable()))
                .formLogin(fl -> fl
                        .loginPage("/login").permitAll()
                        .defaultSuccessUrl("/clientes", true)
                        .failureUrl("/login?error"))
                .logout(lo -> lo.logoutUrl("/logout").logoutSuccessUrl("/").permitAll());
        http.addFilterBefore(new JwtFilter(new JwtUtil(secret)), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}

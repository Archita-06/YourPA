package com.archita.securityconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()  // disable CSRF for Postman testing
            .authorizeHttpRequests()
            .requestMatchers("/yourpa/**").permitAll() // allow registration/login
            .anyRequest().authenticated()
            .and()
            .httpBasic();  // optional, can remove if not using basic auth

        return http.build();
    }
}

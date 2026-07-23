package com.heg.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	 @Bean
	    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        http
	            .cors(Customizer.withDefaults())     // <-- IMPORTANT
	            .csrf(csrf -> csrf.disable())

	            .authorizeHttpRequests(auth -> auth
	                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

	                    .requestMatchers("/api/authority/**").permitAll()
	                    .requestMatchers("/api/history/**").permitAll()

	                    .anyRequest().permitAll()
	            );

	        return http.build();
	    }
}
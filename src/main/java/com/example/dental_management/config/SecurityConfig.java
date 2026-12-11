package com.example.dental_management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;

import com.example.dental_management.service.CustomUserDetailsService;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
	private final CustomUserDetailsService userDetailsService;
	
	public SecurityConfig(CustomUserDetailsService userDetailsService) {
		this.userDetailsService = userDetailsService;
	}
	//Password Encryption
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	//Authentication Provider
	
	@Bean
	public AuthenticationProvider authenticationProvider( PasswordEncoder passwordEncoder) {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder);
		return provider;
	}
	
	//Authentication Managing
	 // 3. Authentication Manager
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider,
            JwtDecoder jwtDecoder,
            JwtAuthenticationConverter jwtAuthenticationConverter) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authenticationProvider(authenticationProvider)

            .exceptionHandling(exception ->
                exception.authenticationEntryPoint(
                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
                )
            )
            
            .oauth2ResourceServer(oauth2 -> oauth2
            	    .jwt(jwt -> jwt
            	        .decoder(jwtDecoder)
            	        .jwtAuthenticationConverter(jwtAuthenticationConverter)
            	    )
            	)

            .authorizeHttpRequests(auth -> auth

                // Authentication endpoints are public
                .requestMatchers("/api/auth/**").permitAll()

                // Anyone can view doctors
                .requestMatchers(HttpMethod.GET,
                    "/api/doctors", "/api/doctors/**").permitAll()

                // Anyone can view doctor availability
                .requestMatchers(HttpMethod.GET,
                    "/api/availability", "/api/availability/**").permitAll()

                // Patients can register
                .requestMatchers(HttpMethod.POST,
                    "/api/patients").permitAll()

                // Patients can book appointments
                .requestMatchers(HttpMethod.POST,
                    "/api/appointments/**").permitAll()

                // Only administrators can manage doctors
                .requestMatchers("/api/doctors", "/api/doctors/**").hasRole("ADMIN")

                // Only administrators can manage availability
                .requestMatchers("/api/availability",
                    "/api/availability/**").hasRole("ADMIN")

                // Patient records are admin-only except registration
                .requestMatchers("/api/patients",
                    "/api/patients/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.GET,
                        "/api/appointments/my-appointments").hasRole("PATIENT")

                .requestMatchers(HttpMethod.PATCH,
                        "/api/appointments/*/my-cancel").hasRole("PATIENT")
                
                // Appointment management is admin-only
                .requestMatchers("/api/appointments",
                    "/api/appointments/**").hasRole("ADMIN")

                // Everything else requires authentication
                .anyRequest().authenticated()
                
                
            );

        return http.build();
    }
}

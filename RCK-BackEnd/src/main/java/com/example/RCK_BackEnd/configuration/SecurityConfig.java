package com.example.RCK_BackEnd.configuration;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import com.example.RCK_BackEnd.security.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

		private final JwtFilter jwtFilter;
		@Value("${app.cors.allowed-origins}")
		private String allowedOrigins;
		
		public SecurityConfig(JwtFilter jwtFilter) {
			this.jwtFilter = jwtFilter;
		}
		
		@Bean
		
		 PasswordEncoder passwordEncoder() {
			return new BCryptPasswordEncoder();
		}
		
		@Bean
		 SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
			http
				.csrf(csrf -> csrf.disable())
				.cors(cors -> cors.configurationSource(request -> {
					CorsConfiguration config = new CorsConfiguration();
				    config.setAllowedOrigins(Arrays.asList(allowedOrigins.split(",")));
				    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
				    config.setAllowedHeaders(List.of("*"));
				    return config;
				}))
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth
						
						.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
						//public endpoints (no login required)
						.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers(HttpMethod.GET, "/api/health").permitAll()
						.requestMatchers(HttpMethod.HEAD, "/api/health").permitAll()
						.requestMatchers(HttpMethod.GET, "/api/assets/**").permitAll()
						.requestMatchers(HttpMethod.HEAD, "/api/assets/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/api/contact").permitAll()
						//Protected admin endpoints (JWT token Required)
						.anyRequest().authenticated()
						
						)
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
			return http.build();
		}
}

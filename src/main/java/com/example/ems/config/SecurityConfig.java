package com.example.ems.config;

import com.example.ems.properties.JwtProperties;
import com.example.ems.security.JwtFilter;
import com.example.ems.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
    public class SecurityConfig {
    private final JwtProperties jwtProperties;;
    private final JwtUtil jwtUtil;

    public SecurityConfig(JwtProperties jwtProperties ,JwtUtil jwtUtil){
        this.jwtProperties = jwtProperties;
        this.jwtUtil = jwtUtil;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        String[] publicUrlsArray = jwtProperties.getPublicUrls().toArray(new String[0]);

        http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(auth -> auth.requestMatchers(publicUrlsArray).permitAll().requestMatchers("/api/**").authenticated().anyRequest().authenticated())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(new JwtFilter(jwtUtil), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

}

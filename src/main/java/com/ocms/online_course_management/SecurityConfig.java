
package com.ocms.online_course_management;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        // Public registration
                        .requestMatchers(
                                "/api/auth/register"
                        ).permitAll()

                        // Anyone can view courses
                        .requestMatchers(
                                HttpMethod.GET, "/api/courses/**"
                        ).permitAll()

                        // Only instructors and admins can create courses
                        .requestMatchers(
                                HttpMethod.POST, "/api/courses/**"
                        ).hasAnyRole("INSTRUCTOR", "ADMIN")

                        // Only instructors and admins can update courses
                        .requestMatchers(
                                HttpMethod.PUT, "/api/courses/**"
                        ).hasAnyRole("INSTRUCTOR", "ADMIN")

                        // Only instructors and admins can delete courses
                        .requestMatchers(
                                HttpMethod.DELETE, "/api/courses/**"
                        ).hasAnyRole("INSTRUCTOR", "ADMIN")

                        // Allow student endpoints during development
                        .requestMatchers(
                                "/api/students/**"
                        ).permitAll()

                        // Allow instructor endpoints during development
                        .requestMatchers(
                                "/api/instructors/**"
                        ).permitAll()

                        // Allow enrollment endpoints during development
                        .requestMatchers(
                                "/api/enrollments/**"
                        ).permitAll()

                        // Allow notification endpoints during development
                        .requestMatchers(
                                "/api/notifications/**"
                        ).permitAll()

                        // All remaining endpoints require authentication
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .formLogin(form -> form.disable());

        return http.build();
    }
}

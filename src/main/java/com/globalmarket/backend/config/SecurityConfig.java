package com.globalmarket.backend.config;


import com.globalmarket.backend.security.JwtAuthenticationFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;

import java.util.List;


@Configuration
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtFilter;


    public SecurityConfig(
            JwtAuthenticationFilter jwtFilter
    ){
        this.jwtFilter = jwtFilter;
    }



    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {


        return http


                .csrf(csrf ->
                        csrf.disable()
                )


                .cors(cors ->
                        cors.configurationSource(request -> {

                            CorsConfiguration config =
                                    new CorsConfiguration();


                            config.setAllowedOrigins(
                                    List.of(
                                            "http://localhost:3000"
                                    )
                            );


                            config.setAllowedMethods(
                                    List.of(
                                            "GET",
                                            "POST",
                                            "PUT",
                                            "DELETE",
                                            "OPTIONS"
                                    )
                            );


                            config.setAllowedHeaders(
                                    List.of("*")
                            );


                            config.setAllowCredentials(true);


                            return config;

                        })
                )


                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )


                .authorizeHttpRequests(auth -> auth


                        // Products visible to customers
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/products",
                                "/api/products/**"
                        )
                        .permitAll()

.requestMatchers(
        HttpMethod.POST,
        "/api/products/**"
)
.authenticated()


.requestMatchers(
        HttpMethod.PUT,
        "/api/products/**"
)
.authenticated()


.requestMatchers(
        HttpMethod.DELETE,
        "/api/products/**"
)
.authenticated()
                        // Login and register
                        .requestMatchers(
                                "/api/auth/**"
                        )
                        .permitAll()


                        // Images
                        .requestMatchers(
                                "/uploads/**"
                        )
                        .permitAll()


                        // File uploads
                        .requestMatchers(
                                "/api/files/**"
                        )
                        .permitAll()


                        // Orders need authentication later
                        .requestMatchers(
                                "/api/orders/**"
                        )
                        .permitAll()
// Dashboard
.requestMatchers(
        "/api/dashboard/**"
)
.permitAll()

                        .anyRequest()
                        .authenticated()

                )


                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                )


                .build();

    }



    @Bean
    public PasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();

    }


}
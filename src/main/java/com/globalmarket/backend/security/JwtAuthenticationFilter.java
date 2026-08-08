package com.globalmarket.backend.security;

import com.globalmarket.backend.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final JwtService jwtService;
    private final UserRepository userRepository;


    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserRepository userRepository
    ) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }


    @Override
protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
)
        throws ServletException, IOException {


    String path = request.getRequestURI();


    // Allow public endpoints
    if(path.startsWith("/api/products")
            || path.startsWith("/api/auth")
            || path.startsWith("/api/files")
            || path.startsWith("/uploads")) {

        filterChain.doFilter(request,response);
        return;
    }



    String authHeader =
            request.getHeader("Authorization");


    if(authHeader == null ||
            !authHeader.startsWith("Bearer ")){

        filterChain.doFilter(request,response);
        return;
    }


    try {


        String token =
                authHeader.substring(7);


       String email = null;

try {

    email = jwtService.extractEmail(token);

}
catch(Exception e){

    filterChain.doFilter(request,response);
    return;

}

        if(email != null &&
                SecurityContextHolder
                .getContext()
                .getAuthentication()==null){


            var user =
                    userRepository
                    .findByEmail(email)
                    .orElse(null);



            if(user != null){


                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                java.util.List.of(
                                    new org.springframework.security.core.authority.SimpleGrantedAuthority(
                                    "ROLE_"+user.getRole()
                                    )
                                )
                        );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);

            }

        }

    }
    catch(Exception e){

        System.out.println("JWT ERROR: "+e.getMessage());
    }

    filterChain.doFilter(request,response);

}
}
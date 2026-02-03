package com.Gmart.User.Gmart.JWT;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }
    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    @Autowired
    private CustomUserService userDetailsService;
    @Autowired
authFilter filter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity.csrf(csrf->csrf.disable()).
                authorizeHttpRequests(auth->auth.requestMatchers("/auth/**").permitAll()
                        .requestMatchers("gmart/user/admin/**").hasRole("Admin").requestMatchers("/gmart/user/user/**").
                        hasAnyRole("Admin","User").anyRequest().authenticated()).addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
        .exceptionHandling(ex->ex.
                        authenticationEntryPoint
                                ((request, response, authException) ->
                                {
                                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                                    response.getWriter().write("Unauthorized request try with valid token or username and password");
                                })).build();
    }
}

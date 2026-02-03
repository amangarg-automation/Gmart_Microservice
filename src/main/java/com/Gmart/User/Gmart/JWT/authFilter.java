package com.Gmart.User.Gmart.JWT;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class authFilter extends OncePerRequestFilter {
    @Autowired
    tokenGenerator generator;
    @Autowired
    CustomUserService customUserService;
    @Override
    public void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       final String headers=request.getHeader("Authorization");
        String username=null;
        String token=null;
        if(headers!=null&&headers.startsWith("Bearer"))
        {
            token=headers.substring(7);
            username=generator.getusername(token);
        }
        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null)
        {
            UserDetails details= customUserService.loadUserByUsername(username);
            if(generator.ValidateToken(token)) {
                UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(details.getUsername(), null, details.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authtoken);
            }
        }
filterChain.doFilter(request,response);
    }
}

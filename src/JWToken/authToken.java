package com.Gmart.User.Gmart.JWToken;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class authToken extends OncePerRequestFilter {
    @Autowired jwtgenerator jwtGenerator;
    @Autowired CustomUserService customUserService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
final String authheader=request.getHeader("Authorization");
 String token=null;
String username=null;
if(authheader!=null&&authheader.startsWith("Bearer"))
{
    token=authheader.substring(7);
    username=jwtGenerator.extractUsername(token);
}
if(username!=null&& SecurityContextHolder.getContext().getAuthentication()==null)
{
    UserDetails details=customUserService.loadUserByUsername(username);
    if(jwtGenerator.validateToken(token))
    {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken=new UsernamePasswordAuthenticationToken(details,null,details.getAuthorities());
SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
    }
}
filterChain.doFilter(request,response);
    }

}

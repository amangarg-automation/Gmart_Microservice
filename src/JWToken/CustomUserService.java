package com.Gmart.User.Gmart.JWToken;

import com.Gmart.User.Gmart.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserService implements UserDetailsService {
@Autowired UserRepo userRepo;
@Override
    public UserDetails loadUserByUsername(String username)
{
    User user=userRepo.findbyusername(username).orElseThrow(()-> new UserNotFoundException("User not found"));
return new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(),
        Collections.singleton(new SimpleGrantedAuthority(user.getRole())));
}
}

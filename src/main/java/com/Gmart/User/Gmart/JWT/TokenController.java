package com.Gmart.User.Gmart.JWT;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class TokenController {
    @Autowired CustomUserService customUserService;
            @Autowired tokenGenerator tokenGenerator;
                    @Autowired UserRepo userRepo;
                    @Autowired
    AuthenticationManager authenticationManager;
@PostMapping("/login")
    public ResponseEntity<String> getToken(@RequestBody RequestDTO requestDTO)
{
    Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
            requestDTO.getUsername(),requestDTO.getPassword()
    ));
    final UserDetails userDetails= customUserService.loadUserByUsername(requestDTO.getUsername());
    String token= tokenGenerator.generateToken(userDetails.getUsername());
 return   ResponseEntity.status(HttpStatus.OK).body(token);
}
}

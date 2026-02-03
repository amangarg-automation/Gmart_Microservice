package com.Gmart.User.Gmart.JWToken;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class tokenController {
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    CustomUserService customUserService;
    @Autowired jwtgenerator jwtGenerator;
    @PostMapping("/login")
    public ResponseEntity<String> gettoken(@RequestBody DTO dto)
    {
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getUsername(),
                        dto.getPassword()
                )
        );
final UserDetails userDetails=customUserService.loadUserByUsername(dto.getUsername());
final String token=jwtGenerator.generatetoken(userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.OK).body(token);
    }
}

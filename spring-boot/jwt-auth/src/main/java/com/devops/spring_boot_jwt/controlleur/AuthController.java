package com.devops.spring_boot_jwt.controlleur;

import com.devops.spring_boot_jwt.service.CustomUserDetailsService.AuthenticationRequest;
import com.devops.spring_boot_jwt.service.CustomUserDetailsService.AuthenticationResponse;
import com.devops.spring_boot_jwt.utility.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserDetailsService userDetailsService;

    @PostMapping("/authenticate")
    public AuthenticationResponse createToken(@RequestBody AuthenticationRequest request) {
        userDetailsService.loadUserByUsername(request.getUsername());
        String jwtToken = jwtUtil.generateToken(request.getUsername());
        return new AuthenticationResponse(jwtToken);
    }
}
package com.ra.Phan_Quyen_Security.controller;

import com.ra.Phan_Quyen_Security.model.User;
import com.ra.Phan_Quyen_Security.model.dto.JwtResponse;
import com.ra.Phan_Quyen_Security.model.dto.LoginRequest;
import com.ra.Phan_Quyen_Security.model.dto.RegisterRequest;
import com.ra.Phan_Quyen_Security.security.JwtTokenProvider;
import com.ra.Phan_Quyen_Security.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserService userService;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtTokenProvider jwtTokenProvider,
                          UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userService = userService;
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUserName(), request.getPassword())
        );
        String token = jwtTokenProvider.generateToken(authentication.getName());
        return new JwtResponse(token);
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
}

package com.MVC.user_management.Auth.Controller;

import com.MVC.user_management.Auth.Dto.AuthResponse;
import com.MVC.user_management.Auth.Dto.LoginRequest;
import com.MVC.user_management.Auth.Dto.RegisterRequest;
import com.MVC.user_management.Auth.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest dto){
        return authService.register(dto);
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest dto)
    {
        return authService.login(dto);
    }
}

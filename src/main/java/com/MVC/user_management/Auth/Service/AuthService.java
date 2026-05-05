package com.MVC.user_management.Auth.Service;

import com.MVC.user_management.Auth.Dto.AuthResponse;
import com.MVC.user_management.Auth.Dto.LoginRequest;
import com.MVC.user_management.Auth.Dto.RegisterRequest;
import com.MVC.user_management.Security.JwtService;
import com.MVC.user_management.User.Entity.Role;
import com.MVC.user_management.User.Entity.User;
import com.MVC.user_management.User.Rpos.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service

public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public AuthService(UserRepo userRepo,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService){
        this.userRepo=userRepo;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
    }
    public AuthResponse register(RegisterRequest dto){
        User user =new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.CUSTOMER);
        userRepo.save(user);
        String token=jwtService.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest dto){
        User user =userRepo.findByEmail(dto.getEmail())
                .orElseThrow(()->new RuntimeException("User not found"));

        if(!passwordEncoder.matches(dto.getPassword(),user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }

        String token=jwtService.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

}

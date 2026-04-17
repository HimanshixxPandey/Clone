package com.springboot.project.clone.Controller;

import com.springboot.project.clone.Dto.Auth.AuthResponse;
import com.springboot.project.clone.Dto.Auth.LoginRequest;
import com.springboot.project.clone.Dto.Auth.SignUpRequest;
import com.springboot.project.clone.Dto.Auth.UserProfilerResponse;
import com.springboot.project.clone.Services.AuthService;
import com.springboot.project.clone.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    ResponseEntity<AuthResponse>signup(@RequestBody  SignUpRequest request){
        return ResponseEntity.ok(authService.signUp(request));

    }

    @PostMapping("/login")
    ResponseEntity<AuthResponse>Login(@RequestBody  LoginRequest request){
        return ResponseEntity.ok(authService.logIn(request));

    }

    @GetMapping("/me")
    ResponseEntity<UserProfilerResponse>getProfile(){
        Long userId = 1L;
        return ResponseEntity.ok(userService.getProfile(userId));

    }
}

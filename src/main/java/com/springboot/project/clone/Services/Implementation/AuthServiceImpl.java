package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Auth.AuthResponse;
import com.springboot.project.clone.Dto.Auth.LoginRequest;
import com.springboot.project.clone.Dto.Auth.SignUpRequest;
import com.springboot.project.clone.Entity.User;
import com.springboot.project.clone.Error.BadRequestException;
import com.springboot.project.clone.Mapper.UserMapper;
import com.springboot.project.clone.Repository.UserRepository;
import com.springboot.project.clone.Security.AuthUtil;
import com.springboot.project.clone.Services.AuthService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class AuthServiceImpl implements AuthService {
    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;
    AuthUtil authUtil;
    AuthenticationManager authenticationManager;
    @Override
    public AuthResponse sign() {
        return null;
    }

    @Override
    public AuthResponse signUp(SignUpRequest request) {
        userRepository.findByUsername(request.username())
                .ifPresent(user -> {
                    throw new BadRequestException(
                            "User already exists with username: " + request.username()
                    );
                });
        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        userRepository.save(user);
        String token = authUtil.generateToken(user);


        return new AuthResponse(token, userMapper.toUserProfilerResponse(user));

    }

    @Override
    public AuthResponse logIn(LoginRequest request) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.username(),
                                request.password()
                        )
                );

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateToken(user);

        return new AuthResponse(token, userMapper.toUserProfilerResponse(user));
    }
}

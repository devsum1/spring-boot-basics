package com.example.uber.ReviewService.service;

import com.example.uber.ReviewService.dto.auth.LoginRequestDto;
import com.example.uber.ReviewService.dto.auth.LoginResponseDto;
import com.example.uber.ReviewService.dto.auth.SignUpRequestDto;
import com.example.uber.ReviewService.dto.auth.SignUpResponseDto;
import com.example.uber.ReviewService.entity.User;
import com.example.uber.ReviewService.repository.UserRepository;
import com.example.uber.ReviewService.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final AuthenticationManager authenticationManager;

    private final JwtUtils jwtUtils;

    private final PasswordEncoder passwordEncoder;

    public SignUpResponseDto signup(SignUpRequestDto signUpRequestDto) {

        Optional<User> existingUser =  this.userRepository.findByUsername(signUpRequestDto.getUsername());

        if(existingUser.isPresent()){
            throw new IllegalArgumentException("user already exists");
        }

        User newUser = new User(signUpRequestDto.getUsername(), this.passwordEncoder.encode(signUpRequestDto.getPassword()));
        this.userRepository.save(newUser);

        return new SignUpResponseDto(newUser.getId(), newUser.getUsername());
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        // this will check the user by using loadUserByUserName
        try {
            Authentication authentication = this.authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
            );
            User user = (User) authentication.getPrincipal();
            String token = this.jwtUtils.createToken(user);
            return new LoginResponseDto(loginRequestDto.getUsername(), token);
        }
        catch (Exception e) {
            throw new IllegalArgumentException("Invalid username or password");
        }
    }
}

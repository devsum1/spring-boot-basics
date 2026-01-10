package com.example.uber.ReviewService.controller;


import com.example.uber.ReviewService.dto.auth.LoginRequestDto;
import com.example.uber.ReviewService.dto.auth.LoginResponseDto;
import com.example.uber.ReviewService.dto.auth.SignUpRequestDto;
import com.example.uber.ReviewService.dto.auth.SignUpResponseDto;
import com.example.uber.ReviewService.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
// use final for RequiredArgsConstructor to work, so spring will inject bean via constructor
public class AuthController {

    private final AuthService authService;

    // controller method must be public so spring can detect it
    @PostMapping("/signup")
    public ResponseEntity<SignUpResponseDto> signUp(@RequestBody SignUpRequestDto signUpRequestDto) {
        SignUpResponseDto signUpResponseDto = this.authService.signup(signUpRequestDto);
        return ResponseEntity.ok(signUpResponseDto);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        LoginResponseDto loginResponseDto = this.authService.login(loginRequestDto);
        return ResponseEntity.ok(loginResponseDto);
    }
}

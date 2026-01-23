package com.ecom.product.controller;

import com.ecom.product.dto.request.LoginRequestDto;
import com.ecom.product.dto.request.RegisterRequestDto;
import com.ecom.product.dto.response.LoginResponseDto;
import com.ecom.product.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/path")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDto request){
        authService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto request){
       LoginResponseDto response =  authService.login(request);

       return ResponseEntity.ok(response);

    }
}

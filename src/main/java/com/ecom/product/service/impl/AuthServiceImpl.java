package com.ecom.product.service.impl;

import com.ecom.product.dto.request.LoginRequestDto;
import com.ecom.product.dto.request.RegisterRequestDto;
import com.ecom.product.dto.response.LoginResponseDto;
import com.ecom.product.exception.ResourceNotFoundException;
import com.ecom.product.repository.UserRepository;
import com.ecom.product.security.JwtUtil;
import com.ecom.product.service.AuthService;
import com.ecom.product.user.Role;
import com.ecom.product.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public void register(RegisterRequestDto request) {
        //Make user Entity
        User user = new User();
        user.setEmail(request.getEmail());

        //Password Encode
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        //Set Role
        user.setRole(Role.valueOf(request.getRole().toUpperCase()));

        //save
        userRepository.save(user);
    }

    @Override
    public LoginResponseDto login(LoginRequestDto request) {
        //Get user from email

       User user =  userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new ResourceNotFoundException("Invalid email or password"));

        //match the password
       boolean passwordMatched =  passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if(!passwordMatched){
            throw new ResourceNotFoundException("Invalid email or password");
        }

        //Jwt generate
       String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return new LoginResponseDto(token);

    }

}

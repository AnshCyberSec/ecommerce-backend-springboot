package com.ecom.product.service;

import com.ecom.product.dto.request.LoginRequestDto;
import com.ecom.product.dto.request.RegisterRequestDto;
import com.ecom.product.dto.response.LoginResponseDto;

public interface AuthService {

    void register(RegisterRequestDto request);

    LoginResponseDto login(LoginRequestDto request);
}

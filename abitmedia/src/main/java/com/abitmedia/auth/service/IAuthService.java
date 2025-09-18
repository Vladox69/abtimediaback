package com.abitmedia.auth.service;

import com.abitmedia.auth.model.request.LoginRequest;
import com.abitmedia.auth.model.request.RegisterRequest;
import com.abitmedia.auth.model.response.TokenResponse;

public interface IAuthService {
    TokenResponse register(RegisterRequest registerRequest);
    TokenResponse login(LoginRequest loginRequest);
}

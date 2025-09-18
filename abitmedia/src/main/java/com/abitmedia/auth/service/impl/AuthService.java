package com.abitmedia.auth.service.impl;

import com.abitmedia.auth.model.request.LoginRequest;
import com.abitmedia.auth.model.request.RegisterRequest;
import com.abitmedia.auth.model.response.TokenResponse;
import com.abitmedia.auth.service.IAuthService;
import com.abitmedia.user.exception.UserAlreadyExistsException;
import com.abitmedia.user.model.dao.UserDao;
import com.abitmedia.user.model.dto.mapper.UserMapper;
import com.abitmedia.user.model.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService implements IAuthService {

    private final PasswordEncoder passwordEncoder;
    private final UserDao userDao;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    @Transactional
    public TokenResponse register(RegisterRequest registerRequest) {
        if(userDao.existsByEmail(registerRequest.email())){
            throw new UserAlreadyExistsException("User with email already exists");
        }
        User user = UserMapper.toRegisterUser(registerRequest);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User userSaved = userDao.save(user);
        String jwtToken = jwtService.generateToken(userSaved);
        String refreshToken = jwtService.generateRefreshToken(userSaved);
        return new TokenResponse(jwtToken,refreshToken);
    }

    @Override
    @Transactional(readOnly = true)
    public TokenResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password()
                )
        );
        User user = userDao
                .findByEmail(loginRequest.email());
        if(user==null){
            throw  new BadCredentialsException("Invalid email or password");
        }
        String jwtToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        return new TokenResponse(jwtToken,refreshToken);
    }

    /*public TokenResponse refreshToken(final String authHeader){
        if(authHeader==null||!authHeader.startsWith("Bearer ")){
            throw new IllegalArgumentException("Invalid Bearer Token");
        }
        final String refreshToken = authHeader.substring(7);
        final String userEmail = jwtService.extractUsername(refreshToken);
        if(userEmail==null){
            throw new IllegalArgumentException("Invalid Refresh Token");
        }
    }*/

}

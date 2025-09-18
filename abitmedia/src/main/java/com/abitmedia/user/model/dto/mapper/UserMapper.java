package com.abitmedia.user.model.dto.mapper;

import com.abitmedia.auth.model.request.RegisterRequest;
import com.abitmedia.user.model.entity.User;

public class UserMapper {

    public static User toRegisterUser(RegisterRequest registerRequest){
        return User
                .builder()
                .name(registerRequest.name())
                .email(registerRequest.email())
                .password(registerRequest.password())
                .build();
    }

}

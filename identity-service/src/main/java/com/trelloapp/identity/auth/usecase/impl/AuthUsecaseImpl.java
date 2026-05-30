package com.trelloapp.identity.auth.usecase.impl;

import com.trelloapp.identity.auth.usecase.AuthUsecase;
import com.trelloapp.identity.auth.usecase.dto.GoogleLoginInputDTO;
import com.trelloapp.identity.auth.usecase.dto.LoginOutputDTO;
import com.trelloapp.identity.jwks.usecase.JwksUsecase;
import com.trelloapp.identity.user.domain.entity.User;
import com.trelloapp.identity.user.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthUsecaseImpl implements AuthUsecase {
    private final UserRepository userRepository;
    private final JwksUsecase jwksUsecase;

    @Override
    @Transactional
    public LoginOutputDTO googleLogin(GoogleLoginInputDTO input) throws Exception {
        Optional<User> optUser = userRepository.findUserByEmail(input.email());
        User user;
        if(optUser.isEmpty()) {
            // if user not exist create
            user = User.createUserFromGoogle(input);
            userRepository.save(user);
        } else {
            // else get current
            user = optUser.get();
        }
        //generate access token
        String accessToken = jwksUsecase.generateToken(user);
        return new LoginOutputDTO(accessToken);
    }
}

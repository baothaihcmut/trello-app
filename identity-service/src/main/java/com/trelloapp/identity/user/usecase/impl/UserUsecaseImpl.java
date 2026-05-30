package com.trelloapp.identity.user.usecase.impl;

import com.trelloapp.identity.user.domain.entity.User;
import com.trelloapp.identity.user.repositories.UserRepository;
import com.trelloapp.identity.user.usecase.UserUsecase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserUsecaseImpl implements UserUsecase {
    private final UserRepository userRepository;
    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }
}

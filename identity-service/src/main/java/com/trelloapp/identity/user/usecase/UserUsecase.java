package com.trelloapp.identity.user.usecase;

import com.trelloapp.identity.user.domain.entity.User;

import java.util.Optional;

public interface UserUsecase {
    Optional<User> getUserByEmail(String email);
}

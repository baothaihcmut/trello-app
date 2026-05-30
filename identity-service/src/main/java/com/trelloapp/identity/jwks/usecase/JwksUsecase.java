package com.trelloapp.identity.jwks.usecase;

import com.trelloapp.identity.user.domain.entity.User;

public interface JwksUsecase {
    String generateToken(User user) throws Exception;
}

package com.trelloapp.identity.auth.usecase;

import com.trelloapp.identity.auth.usecase.dto.GoogleLoginInputDTO;
import com.trelloapp.identity.auth.usecase.dto.LoginOutputDTO;

public interface AuthUsecase {
    LoginOutputDTO googleLogin(GoogleLoginInputDTO input) throws Exception;
}

package com.trelloapp.identity.auth.delivery.grpc.service;

import com.trelloapp.identity.auth.delivery.grpc.proto.AuthServiceGrpc;
import com.trelloapp.identity.auth.delivery.grpc.proto.GoogleLoginRequest;
import com.trelloapp.identity.auth.proto.LoginResponse;
import com.trelloapp.identity.auth.usecase.AuthUsecase;
import com.trelloapp.identity.auth.usecase.dto.GoogleLoginInputDTO;
import com.trelloapp.identity.auth.usecase.dto.LoginOutputDTO;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

@Slf4j
@GrpcService
@RequiredArgsConstructor
public class GrpcAuthService extends AuthServiceGrpc.AuthServiceImplBase {
    private final AuthUsecase authUsecase;
    @Override
    public void googleLogin(
            GoogleLoginRequest request,
            StreamObserver<LoginResponse> responseStreamObserver
    ) {
        GoogleLoginInputDTO dto = new GoogleLoginInputDTO(
                request.getEmail(),
                request.getFirstName(),
                request.getLastName(),
                request.getAvatarUrl()
        );
        try {
            LoginOutputDTO output = authUsecase.googleLogin(dto);
            responseStreamObserver.onNext(
                    LoginResponse.newBuilder()
                            .setAccessToken(output.accessToken())
                            .build());
        } catch (Exception e) {
            log.error(String.valueOf(e.getCause()));
        }
    };
}

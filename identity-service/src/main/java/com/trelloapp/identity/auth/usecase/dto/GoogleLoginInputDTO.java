package com.trelloapp.identity.auth.usecase.dto;

public record GoogleLoginInputDTO(
        String email,
        String firstName,
        String lastName,
        String avatarUrl
) {}
